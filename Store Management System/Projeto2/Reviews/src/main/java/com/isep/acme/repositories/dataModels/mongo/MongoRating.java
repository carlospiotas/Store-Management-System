package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.Rating;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import javax.validation.constraints.NotNull;
import java.util.Objects;

@Document
public class MongoRating {

    @Id
    private String idRating;

    private long version;

    @NotNull
    private Double rate;

    protected MongoRating(){}

    public MongoRating(String idRating, long version, Double rate) {
        this.idRating = Objects.requireNonNull(idRating);
        this.version = Objects.requireNonNull(version);
        setRate(rate);
    }

    public MongoRating(Rating rating) {
        setRate(rating.getRate());
    }

    public MongoRating(Double rate) {
        setRate(rate);
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Rating toDomain (){
        return new Rating(rate);
    }
}
