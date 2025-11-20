package com.isep.acme.services;

import com.isep.acme.model.Review;

import java.util.List;

public interface IRecomendationReviews {

    public List<Review> organizeReviews(List<Review> reviewList);
}
