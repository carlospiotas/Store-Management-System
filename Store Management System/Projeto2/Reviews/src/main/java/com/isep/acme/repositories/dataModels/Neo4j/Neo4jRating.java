package com.isep.acme.repositories.dataModels.Neo4j;

import com.isep.acme.model.Rating;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Property;

import java.util.Objects;

public class Neo4jRating {
    @Id
    private String idRating;

    private long version;

    @Property (name = "rate")
    private Double rate;

    protected Neo4jRating(){}

    public Neo4jRating(String idRating, long version, Double rate) {
        this.idRating = Objects.requireNonNull(idRating);
        this.version = Objects.requireNonNull(version);
        setRate(rate);
    }

    public Neo4jRating(Rating rating) {
        setRate(rating.getRate());
    }

    public Neo4jRating(Double rate) {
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
