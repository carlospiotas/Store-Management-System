package com.isep.acme.repositories.MongoRepository;

import com.isep.acme.model.ProductMapper;
import com.isep.acme.model.User;
import com.isep.acme.repositories.IRepos.IUserRepository;
import com.isep.acme.repositories.dataModels.mongo.MongoUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.Optional;

public class MongoUserRepository implements IUserRepository {


    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public User save(User entity) {
        MongoUser user = new MongoUser(entity);
        return mongoTemplate.save(user).toDomain();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        Query query = new Query(Criteria.where("username").is(username));
        MongoUser mu = mongoTemplate.findOne(query, MongoUser.class);
        if (mu == null){
            return Optional.empty();
        }
        return Optional.of(mu.toDomain());
    }

    @Override
    public Optional<User> findById(String userId) {
        Query query = new Query(Criteria.where("userId").is(userId));
        MongoUser mu = mongoTemplate.findOne(query, MongoUser.class);
        if (mu == null){
            return Optional.empty();
        }
        return Optional.of(mu.toDomain());
    }
}
