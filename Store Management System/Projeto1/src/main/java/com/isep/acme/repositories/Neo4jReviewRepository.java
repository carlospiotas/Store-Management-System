package com.isep.acme.repositories;

import com.isep.acme.model.Product;
import com.isep.acme.model.Review;
import com.isep.acme.model.User;
import com.isep.acme.repositories.IRepos.IReviewRepository;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jReview;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Neo4jReviewRepository implements IReviewRepository {

    @Autowired
    private Neo4jTemplate neo4jTemplate;

    @Override
    public Optional<List<Review>> findByProductId(Product product) {
        String cypherQuery = "MATCH (r:Neo4jReview)-[:Belongs_to_product]->(u:Neo4jProduct) WHERE id(u) = "+product.getProductID()+" RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);

        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findPendingReviews() {
        String cypherQuery = "MATCH (r:Neo4jReview {approvalStatus : 'pending'}) RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);

        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findActiveReviews() {
        String cypherQuery = "MATCH (r:Neo4jReview {approvalStatus : 'approved'}) RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);

        }
        return Optional.of(list);
    }


    @Override
    public Optional<List<Review>> findByProductIdStatus(Product product, String status) {
        String cypherQuery = "MATCH (r:Neo4jReview {approvalStatus : '"+status+"'})-[:Belongs_to_product]->(u:Neo4jProduct  {sku: '"+product.getSku()+"'})  RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);

        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findByUserId(User user) {
        String cypherQuery = "MATCH (r:Neo4jReview)-[:Belongs_to_user]->(u:Neo4jUser) WHERE id(u) = "+user.getUserId()+" RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);

        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> getReviews() {
        String cypherQuery = "MATCH (r:Neo4jReview) RETURN r";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviews.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);
        }
        return Optional.of(list);
    }

    @Override
    public Optional<List<Review>> findAll() {
        String cypherQuery = "MATCH (n:Neo4jReview) RETURN n";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        if (!reviews.isEmpty()) {
            List<Review> list = new ArrayList<>();
            for (Neo4jReview nr : reviews) {
                list.add(nr.toDomain());
            }
            return Optional.of(list);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Review> save(Review review) {
        String funFact = review.getFunFact().replaceAll("[\"']", "");
        String cypherQuery = "CREATE (n:Neo4jReview {funFact : '" + funFact + "' , approvalStatus:'" + review.getApprovalStatus() + "' ,reviewText:'" + review.getReviewText() + "'" +
                " ,report : '"+review.getReport()+"' , publishingDate : '"+review.getPublishingDate()+"' , funFact: '"+review.getFunFact()+"'}) " +
                " WITH n "+
                " MATCH  (p:Neo4jProduct {sku: '"+review.getProduct().getSku()+"'}) " +
                " CREATE (n)-[:Belongs_to_product]->(p)" +
                " WITH n" +
                " MATCH  (k:Neo4jUser {username: '"+review.getUser().getUsername()+"'}) " +
                " CREATE (n)-[:Belongs_to_user]->(k)" +
                " Return n";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        if (reviews.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(reviews.get(0).toDomain());
    }

    @Override
    public Optional<Review> findById(String id) {
        String cypherQuery = "MATCH (n:Neo4jReview) WHERE ID(n) ="+ id +" RETURN n";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }
        Review r = new Review(reviews.get(0).getIdReview(),reviews.get(0).getReviewText(),reviews.get(0).getPublishingDate(),reviews.get(0).getProduct(),reviews.get(0).getFunFact(),reviews.get(0).getRating(),reviews.get(0).getUser());
        return Optional.of(r);
    }

    @Override
    public void delete(Review review)
    {
        String cypherQuery = "MATCH (n:Neo4jReview) WHERE ID(n) ="+review.getIdReview()+" Detach delete n";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
    }
}
