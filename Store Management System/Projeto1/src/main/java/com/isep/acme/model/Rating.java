package com.isep.acme.model;



import javax.persistence.*;
import java.util.Objects;

@Entity
public class Rating {

    @Id
    private String idRating;

    @Version
    private long version;

    @Column(nullable = false)
    private Double rate;

    protected Rating(){}

    public Rating(String idRating, long version, Double rate) {
        this.idRating = Objects.requireNonNull(idRating);
        this.version = Objects.requireNonNull(version);
        setRate(rate);
    }

    public Rating(String idRating, Double rate) {
        this.idRating = Objects.requireNonNull(idRating);
        setRate(rate);
    }

    public Rating(Double rate) {
        setRate(rate);
    }

    public Double getRate() {
        return rate;
    }

    public String getID() {
        return idRating;
    }


    public void setRate(Double rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return "Rating{" +
                "idRating='" + idRating + '\'' +
                ", version=" + version +
                ", rate=" + rate +
                '}';
    }
}
