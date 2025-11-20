package com.isep.acme.model;

import com.isep.acme.repositories.dataModels.mongo.MongoProduct;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jProduct;

import java.util.ArrayList;
import java.util.List;

public class ProductMapper {

    public ProductDTO toDTO(Product product){
        return new ProductDTO(product.getSku(), product.getDesignation());
    }

    public List<ProductDTO> toDTO (Iterable<Product> productList){
        if (productList ==null){
            return null;
        }
        List<ProductDTO> list =new ArrayList<>();
        for (Product product:productList) {
            ProductDTO p = new ProductDTO(product.getSku(),product.getDesignation());
            list.add(p);
        }
        return list;
    }

    public ProductDetailDTO toDetailsDTO(Product product){
        return new ProductDetailDTO(product.getSku(), product.getDesignation(),product.getDescription());
    }

    public MongoProduct toMongo(Product product){
        return new MongoProduct(product.getSku(),product.getDesignation(),product.getDescription());
    }

    public Neo4jProduct toNeo4j(Product product){
        return new Neo4jProduct(product.getSku(),product.getDesignation(),product.getDescription());
    }

    public Product toDomain(MongoProduct product){
        if (product ==null){
            return null;
        }
        return new Product(product.getSku(),product.getDesignation(),product.getDescription());
    }

    public Product toDomainNeo4j(Neo4jProduct product){
        if (product ==null){
            return null;
        }
        return new Product(product.getProductID().toString(), product.getSku(),product.getDesignation(),product.getDescription());
    }

    public List<Product> toDomain (Iterable<MongoProduct> mongoProductList){
        List<Product> list =new ArrayList<>();
        for (MongoProduct mongoProduct:mongoProductList) {
            Product p = new Product(mongoProduct.getSku(),mongoProduct.getDesignation(),mongoProduct.getDescription());
            list.add(p);
        }
        return list;
    }

    public List<Product> toDomainNeo4j (Iterable<Neo4jProduct> neo4jProductList){
        List<Product> list =new ArrayList<>();
        for (Neo4jProduct neo4jProduct:neo4jProductList) {
            Product p = new Product(neo4jProduct.getSku(),neo4jProduct.getDesignation(),neo4jProduct.getDescription());
            list.add(p);
        }
        return list;
    }
}
