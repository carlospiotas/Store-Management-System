package com.isep.acme.services;

import java.util.List;

import com.isep.acme.model.*;

public interface ReviewService {

    Iterable<Review> getAll();

    List<ReviewDTO> getReviewsOfProduct(String sku, String status);

    ReviewDTO create(CreateReviewDTO createReviewDTO, String sku);

    boolean addVoteToReview(String reviewID, VoteReviewDTO voteReviewDTO);

    Double getWeightedAverage(Product product);

    Boolean DeleteReview(String reviewId);

    List<ReviewDTO> findPendingReview();

    ReviewDTO moderateReview(String reviewID, String approved);

    List<ReviewDTO> findReviewsByUser(String userID);

    List<ReviewDTO> getReviewsOrganized();
    List<ReviewDTO> getReviewsPublished();

    ReviewDTO addAccept(String review, String userID);
}
