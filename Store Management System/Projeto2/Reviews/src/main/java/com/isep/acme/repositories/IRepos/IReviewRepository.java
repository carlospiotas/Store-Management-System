package com.isep.acme.repositories.IRepos;

import com.isep.acme.model.Product;
import com.isep.acme.model.Review;
import com.isep.acme.model.User;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IReviewRepository {

    Optional<List<Review>> findByProductId(Product product);

    Optional<List<Review>> findPendingReviews();

    Optional<List<Review>> findActiveReviews();

    Optional<List<Review>> findByProductIdStatus(Product product, String status);

    Optional<List<Review>> findByUserId(User user);

    Optional<List<Review>> getReviews();

    Optional<List<Review>> findAll();

    Optional<List<Review>> getReviewsPublished();

    Optional<Review> save(Review review);

    Optional<Review> findById(String id);

    void delete(Review review);

    Optional<Review> addAccept(String reviewId , String userId);
}
