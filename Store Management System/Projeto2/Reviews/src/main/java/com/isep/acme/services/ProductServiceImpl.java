package com.isep.acme.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.isep.acme.RabbitMQ.ReviewProducer;
import com.isep.acme.model.*;
import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.repositories.ProductRepository;

import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private IProductRepository repository;

    @Autowired
    private ReviewProducer producer;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final ProductMapper mapper = new ProductMapper();

    @Value("${algorithm.sku}")
    private String skuAlgorithm;

    @Override
    public Optional<Product> getProductBySku( final String sku ) {

        return repository.findBySku(sku);
    }

    @Override
    public Optional<ProductDTO> findBySku(String sku) {
        final Optional<Product> product = repository.findBySku(sku);

        if( product.isEmpty() )
            return Optional.empty();
        else
            return Optional.of( product.get().toDto() );
    }


    @Override
    public Iterable<ProductDTO> findByDesignation(final String designation) {
        Iterable<Product> p = repository.findByDesignation(designation);

        return mapper.toDTO(p);
    }

    @Override
    public Iterable<ProductDTO> getCatalog() {
        Iterable<Product> p = repository.findAll();

        return mapper.toDTO(p);
    }

    public ProductDetailDTO getDetails(String sku) {

        Optional<Product> p = repository.findBySku(sku);

        if (p.isEmpty())
            return null;
        else
            return new ProductDetailDTO(p.get().getSku(), p.get().getDesignation(), p.get().getDescription());
    }


    @SneakyThrows //Caso seja utilizado o metodo do GeneratorSku2
    @Override
    public ProductDTO create(final Product product){
        try {
            // Carrega a classe usando o ClassLoader
            Class<?> clazz = Class.forName(skuAlgorithm);

            // Obtém o construtor padrão da classe
            Constructor<?> constructor = clazz.getConstructor();

            // Instancia a classe
            IGeneratorSKU instance = (IGeneratorSKU) constructor.newInstance();


            final Product temp = new Product(instance.CreateSKU(product.getDesignation()), product.getDesignation(), product.getDescription());
            Product product1 = repository.save(temp);
            producer.sendMessage(objectMapper.writeValueAsString(product1),"product_create");
            return mapper.toDTO(product1);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public void create(String product){
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = null;
        try {
            jsonNode = objectMapper.readTree(product);
            Product productModel = new Product(jsonNode.get("sku").toString().replace("\"",""),jsonNode.get("designation").toString().replace("\"",""),jsonNode.get("description").toString().replace("\"",""));
            repository.save(productModel);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        System.out.println("jsonNode"+jsonNode);
    }

    @Override
    public ProductDTO updateBySku(String sku, Product product) {

        final Optional<Product> productToUpdate = repository.findBySku(sku);

        if( productToUpdate.isEmpty() ) return null;
        productToUpdate.get().updateProduct(product);
        Product productUpdated = repository.updateBySku(sku, productToUpdate.get());

        return mapper.toDTO( productUpdated);
    }

    @Override
    public void deleteBySku(String sku) {
        repository.deleteBySku(sku);
    }
}
