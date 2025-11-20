package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.AggregatedRating;
import com.isep.acme.model.Product;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document
public class MongoAggregatedRating {

    @Id
    private String aggregatedId;


    private double average;

    private String productSku;

    protected MongoAggregatedRating() {}

    public MongoAggregatedRating(double average, Product product) {
        this.average = average;
        this.productSku = product.getSku();
    }

    public MongoAggregatedRating(AggregatedRating aggregatedRating) {
        this.average = aggregatedRating.getAverage();
        this.productSku = aggregatedRating.getProduct().getSku();
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public String getProduct() {
        return productSku;
    }

    public void setProduct(Product product) {
        this.productSku = product.getSku();
    }

    public String getAggregatedId() {
        return aggregatedId;
    }

    public AggregatedRating toDomain(){
        return new AggregatedRating(average,new Product(productSku));
    }
}
