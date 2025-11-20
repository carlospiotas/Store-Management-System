package com.isep.acme.services;

import com.isep.acme.model.Review;

import java.util.List;

//This algoritm is only for testing purposes, in case there are reviews with no votes
public class RecomendationAlgoritmNoFilters implements IRecomendationReviews{

    @Override
    public List<Review> organizeReviews(List<Review> reviewList)
    {
        return reviewList;
    }
}
