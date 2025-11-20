package com.isep.acme.repositories.MongoRepository;

import com.isep.acme.model.Rating;
import com.isep.acme.repositories.IRepos.IRatingRepository;
import com.isep.acme.repositories.dataModels.mongo.MongoRating;
import com.isep.acme.repositories.dataModels.mongo.MongoUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.Optional;

public class MongoRatingRepository implements IRatingRepository {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public Optional<Rating> findByRate(Double rate) {
        Query query = new Query(Criteria.where("rate").is(rate));
        MongoRating ru = mongoTemplate.findOne(query, MongoRating.class);
        if (ru == null){
            return Optional.empty();
        }
        return Optional.of(ru.toDomain());
    }

    @Override
    public Optional<Rating> save(Rating rating) {
        MongoRating rm = new MongoRating (rating);
        return Optional.ofNullable(mongoTemplate.save(rm).toDomain());
    }
}
