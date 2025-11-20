package com.isep.acme.repositories.MongoRepository;

import com.isep.acme.model.AggregatedRating;
import com.isep.acme.model.Product;
import com.isep.acme.repositories.IRepos.IAggregatedRatingRepository;
import com.isep.acme.repositories.dataModels.mongo.MongoAggregatedRating;
import com.isep.acme.repositories.dataModels.mongo.MongoReview;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.Optional;

public class MongoAggregatedRatingRepository implements IAggregatedRatingRepository {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public Optional<AggregatedRating> findByProductId(Product product) {
        return Optional.empty();
    }

    @Override
    public Optional<AggregatedRating> save(AggregatedRating aggregatedRating) {
        MongoAggregatedRating user = new MongoAggregatedRating(aggregatedRating);
        return Optional.ofNullable(mongoTemplate.save(user).toDomain());
    }
}
