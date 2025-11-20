package com.isep.acme.model;

import com.isep.acme.repositories.dataModels.mongo.MongoProduct;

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

    public Product toDomain(MongoProduct product){
        if (product ==null){
            return null;
        }
        return new Product(product.getSku(),product.getDesignation(),product.getDescription());
    }

    public List<Product> toDomain (Iterable<MongoProduct> mongoProductList){
        List<Product> list =new ArrayList<>();
        for (MongoProduct mongoProduct:mongoProductList) {
            Product p = new Product(mongoProduct.getSku(),mongoProduct.getDesignation(),mongoProduct.getDescription());
            list.add(p);
        }
        return list;
    }
}
