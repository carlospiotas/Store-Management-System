package com.isep.acme.repositories.Neo4jRepository;

import com.isep.acme.model.AggregatedRating;
import com.isep.acme.model.Product;
import com.isep.acme.repositories.IRepos.IAggregatedRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.Optional;

public class Neo4jAggregatedRatingRepository implements IAggregatedRatingRepository {

    @Autowired
    private Neo4jTemplate neo4jTemplate;

    @Override
    public Optional<AggregatedRating> findByProductId(Product product) {
        return Optional.empty();
    }

    @Override
    public Optional<AggregatedRating> save(AggregatedRating aggregatedRating) {
        return Optional.empty();
    }
}
