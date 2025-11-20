package com.isep.acme.repositories.dataModels.JPA;

import com.isep.acme.model.AggregatedRating;

import javax.persistence.*;
@Entity
public class AggregatedRatingJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long aggregatedId;

    @Column()
    private double average;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, optional = true)
    private ProductJPA product;

    protected AggregatedRatingJPA() {}

    public AggregatedRatingJPA(double average, ProductJPA product) {
        this.average = average;
        this.product = product;
    }

    public AggregatedRatingJPA(AggregatedRating ar) {
        this.average = ar.getAverage();
        this.product = new ProductJPA(ar.getProduct());
    }

    public AggregatedRating toModel(){
        return new AggregatedRating(this.average, this.product.toModel());
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public ProductJPA getProduct() {
        return product;
    }

    public void setProduct(ProductJPA product) {
        this.product = product;
    }

    public Long getAggregatedId() {
        return aggregatedId;
    }
}
