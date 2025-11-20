package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.Product;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import java.util.Objects;

@Document
public class MongoProduct {

    @Id
    private String productID;

    @Indexed(unique = true)
    public String sku;

    @NotNull
    private String designation;

    @NotNull
    private String description;

    protected MongoProduct(){}

    public MongoProduct(final String productID, final String sku) {
        this.productID = Objects.requireNonNull(productID);
        setSku(sku);
    }

    public MongoProduct(final String productID, final String sku, final String designation, final String description) {
        this(productID, sku);
        setDescription(description);
        setDesignation(designation);
    }

    public MongoProduct(Product product) {
        this(product.getProductID(), product.getSku());
        setDescription(product.getDescription());
        setDesignation(product.getDesignation());
    }

    public MongoProduct(final String sku) {
        setSku(sku);
    }

    public MongoProduct(final String sku, final String designation, final String description) {
        this(sku);
        setDescription(description);
        setDesignation(designation);
    }

    public void setSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU is a mandatory attribute of Product.");
        }/*
        if (sku.length() != 12) {
            throw new IllegalArgumentException("SKU must be 12 characters long.");
        }
        */

        this.sku = sku;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        if (designation == null || designation.isBlank()) {
            throw new IllegalArgumentException("Designation is a mandatory attribute of Product.");
        }
        if (designation.length() > 50) {
            throw new IllegalArgumentException("Designation must not be greater than 50 characters.");
        }
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is a mandatory attribute of Product.");
        }

        if (description.length() > 1200) {
            throw new IllegalArgumentException("Description must not be greater than 1200 characters.");
        }

        this.description = description;
    }

    public String getSku() {
        return sku;
    }

    public Product toDomain(){
        return new Product(productID,sku,designation,description);
    }


    public void updateProduct(MongoProduct p) {
        setDesignation(p.designation);
        setDescription(p.description);
    }

    public String getProductID() {
        return productID;
    }

    @Override
    public String toString() {
        return "MongoProduct{" +
                "productID=" + productID +
                ", sku='" + sku + '\'' +
                ", designation='" + designation + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
