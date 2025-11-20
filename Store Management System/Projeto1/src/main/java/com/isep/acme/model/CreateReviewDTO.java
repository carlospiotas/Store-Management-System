package com.isep.acme.model;

public class CreateReviewDTO {

    private String reviewText;

    private String username;

    private Double rating;

    public CreateReviewDTO(){}

    public CreateReviewDTO(String reviewText) {
        this.reviewText = reviewText;
    }

    public CreateReviewDTO(Double rating) {
        this.rating = rating;
    }

    public CreateReviewDTO(String reviewText, String username, Double rating) {
        this.reviewText = reviewText;
        this.username = username;
        this.rating = rating;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public String getUserID() {
        return username;
    }

    public void setUserID(String username) {
        this.username = username;
    }


}
