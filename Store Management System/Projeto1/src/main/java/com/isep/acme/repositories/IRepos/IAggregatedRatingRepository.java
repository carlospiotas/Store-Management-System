package com.isep.acme.repositories.IRepos;

import com.isep.acme.model.AggregatedRating;
import com.isep.acme.model.Product;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface IAggregatedRatingRepository {


    Optional<AggregatedRating> findByProductId(Product product);


    Optional<AggregatedRating> save(AggregatedRating aggregatedRating);


}
