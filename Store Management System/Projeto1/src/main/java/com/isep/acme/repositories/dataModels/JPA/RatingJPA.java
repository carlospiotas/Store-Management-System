package com.isep.acme.repositories.dataModels.JPA;

import com.isep.acme.model.Rating;

import javax.persistence.*;
import java.util.Objects;
@Entity
public class RatingJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idRating;

    @Version
    private long version;

    @Column(nullable = false)
    private Double rate;

    protected RatingJPA(){}

    public RatingJPA(Long idRating, long version, Double rate) {
        this.idRating = Objects.requireNonNull(idRating);
        this.version = Objects.requireNonNull(version);
        setRate(rate);
    }

    public RatingJPA(Rating rating) {
        this.rate = rating.getRate();
    }

    public RatingJPA(Rating rating, String id) {
        this.idRating = Long.parseLong(id);
        this.rate = rating.getRate();
    }

    public RatingJPA(Double rate) {
        setRate(rate);
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Rating toModel(){
        return new Rating(idRating.toString(),rate);
    }

    @Override
    public String toString() {
        return "RatingJPA{" +
                "idRating=" + idRating +
                ", version=" + version +
                ", rate=" + rate +
                '}';
    }
}
