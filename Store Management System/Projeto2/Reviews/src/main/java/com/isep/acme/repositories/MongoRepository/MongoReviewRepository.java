package com.isep.acme.repositories.MongoRepository;

import com.isep.acme.model.Product;
import com.isep.acme.model.Review;
import com.isep.acme.model.User;
import com.isep.acme.repositories.IRepos.IReviewRepository;
import com.isep.acme.repositories.dataModels.mongo.MongoProduct;
import com.isep.acme.repositories.dataModels.mongo.MongoReview;
import com.isep.acme.repositories.dataModels.mongo.MongoUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MongoReviewRepository implements IReviewRepository {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public Optional<List<Review>> findByProductId(Product product) {
        Query query = new Query(Criteria.where("productSku").is(product.getSku()));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        List<Review> list = new ArrayList<>();
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }


    @Override
    public Optional<List<Review>> findPendingReviews() {
        Query query = new Query(Criteria.where("approvalStatus").is("pending"));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findActiveReviews() {
        Query query = new Query(Criteria.where("approvalStatus").is("active"));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findByProductIdStatus(Product product, String status) {
        Query query = new Query(Criteria.where("productSku").is(product.getSku()).and("approvalStatus").is(status))
                .with(Sort.by(Sort.Direction.DESC, "publishingDate"));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findByUserId(User user) {
        Query query = new Query(Criteria.where("userUsername").is(user.getUsername()))
                .with(Sort.by(Sort.Direction.DESC, "publishingDate"));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> getReviews() {
        Query query = new Query();
        query.with(Sort.by(Sort.Order.desc("upVote.size")));
        List<MongoReview> mongoReviewList = mongoTemplate.find(query, MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);

    }

    @Override
    public Optional<List<Review>> findAll() {
        List<MongoReview> mongoReviewList = mongoTemplate.findAll(MongoReview.class);
        if (mongoReviewList.size()==0){
            return Optional.empty();
        }
        List<Review> list = new ArrayList<>();
        for (MongoReview mr: mongoReviewList) {
            list.add(mr.toDomain());
        }
        return Optional.of(list);
    }

    @Override
    public Optional<Review> save(Review review) {
        MongoReview user = new MongoReview(review);
        MongoReview review1 = mongoTemplate.save(user);
        return Optional.ofNullable(review1.toDomain());
    }

    @Override
    public Optional<Review> findById(String reviewID) {
        Query query = new Query(Criteria.where("idReview").is(reviewID));
        MongoReview mongo = mongoTemplate.findOne(query, MongoReview.class);
        if (mongo == null){
            return Optional.empty();
        }
        return Optional.of(mongoTemplate.findOne(query, MongoReview.class).toDomain());
    }
    /*public Optional<Review> findById(String id) {

        MongoReview mongoReview = mongoTemplate.findById(id ,MongoReview.class);
        System.out.println(mongoReview);
        return Optional.ofNullable(mongoReview.toDomain());
    }*/

    @Override
    public void delete(Review review) {

    }

    @Override
    public Optional<Review> addAccept(String reviewId , String userId) {
        return null;
    }

    public Optional<List<Review>> getReviewsPublished() {return null;}
}
