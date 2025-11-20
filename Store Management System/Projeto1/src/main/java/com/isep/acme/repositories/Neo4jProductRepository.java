package com.isep.acme.repositories;

import com.isep.acme.model.Product;
import com.isep.acme.model.ProductMapper;
import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.List;
import java.util.Optional;

public class Neo4jProductRepository implements IProductRepository {

    private final ProductMapper mapper = new ProductMapper();

    @Autowired
    private Neo4jTemplate neo4jTemplate;
    @Override
    public List<Product> findByDesignation(String designation) {
        String cypherQuery = "MATCH (p:Neo4jProduct {designation:'"+designation+"'}) return p";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        return mapper.toDomainNeo4j(products);
    }

    @Override
    public List<Product> findAll() {
        String cypherQuery = "MATCH (p:Neo4jProduct) return p";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        return mapper.toDomainNeo4j(products);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        String cypherQuery = "MATCH (p:Neo4jProduct {sku:'"+sku+"'}) return p";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        System.out.println(products.get(0).getProductID() + "IDDD PRODUTO");
        if(products.size() == 0)
        {
            return Optional.empty();
        }
        Neo4jProduct neo4jProduct = new Neo4jProduct(products.get(0).getProductID(), products.get(0).getSku(), products.get(0).getDesignation(), products.get(0).getDescription());
        return Optional.ofNullable(mapper.toDomainNeo4j(neo4jProduct));
    }

    @Override
    public void deleteBySku(String sku) {
        String cypherQuery = "MATCH (p:Neo4jProduct {sku:'"+sku+"'}) return p";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        if(!products.isEmpty())
        {
            neo4jTemplate.deleteById(products.get(0).getProductID(),Neo4jProduct.class);
        }
    }

    @Override
    public Product updateBySku(String sku, Product p) {

        String cypherQuery = "MATCH (p:Neo4jProduct {sku:'"+sku+"'}) SET p.sku = '" +p.getSku() + "' ,p.description = '" + p.getDescription() + "' ,p.designation = '" +p.getDesignation() + "' return p";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        if(products.size() == 0)
        {
            return null;
        }
        return mapper.toDomainNeo4j(products.get(0));
    }


    @Override
    public Product save(Product product) {
        return mapper.toDomainNeo4j(neo4jTemplate.save(mapper.toNeo4j(product)));
    }

    @Override
    public Optional<Product> findById(Long productID) {
        String cypherQuery = "MATCH (n:Neo4jProduct) WHERE ID(n) ="+productID+"RETURN n";
        List<Neo4jProduct> products = neo4jTemplate.findAll(cypherQuery, Neo4jProduct.class);
        Neo4jProduct neo4jProduct = new Neo4jProduct(products.get(0).getProductID(), products.get(0).getSku(), products.get(0).getDesignation(), products.get(0).getDescription());
        return Optional.ofNullable(mapper.toDomainNeo4j(neo4jProduct));
    }
}


