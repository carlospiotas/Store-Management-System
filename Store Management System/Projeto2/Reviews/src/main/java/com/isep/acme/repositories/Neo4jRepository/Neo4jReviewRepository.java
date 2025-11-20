package com.isep.acme.repositories.Neo4jRepository;

import com.isep.acme.model.Product;
import com.isep.acme.model.Rating;
import com.isep.acme.model.Review;
import com.isep.acme.model.User;
import com.isep.acme.repositories.IRepos.IReviewRepository;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jProduct;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jReview;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.*;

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
        String cypherQuery = "MATCH (r:Neo4jReview) RETURN r ORDER BY ID(r) DESC";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);

        String getIds = "MATCH (r:Neo4jReview) RETURN { id: toString(ID(r))} ORDER BY ID(r) DESC";
        List<Neo4jReview> reviewsId = neo4jTemplate.findAll(getIds, Neo4jReview.class);

        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            System.out.println("getReviews id ->"+reviews.get(i).getIdReview());
            Review r = new Review(reviewsId.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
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
    public Optional<List<Review>> getReviewsPublished() {
        String cypherQuery = "MATCH (n:Neo4jReview {isPublished: 'true'}) RETURN n ORDER BY ID(n) DESC";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);

        String getIds = "MATCH (r:Neo4jReview {isPublished: true}) RETURN { id: toString(ID(r))} ORDER BY ID(r) DESC";
        List<Neo4jReview> reviewsId = neo4jTemplate.findAll(getIds, Neo4jReview.class);

        List <Review> list = new ArrayList<>();
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }

        for(int i=0;i<reviews.size();i++)
        {
            Review r = new Review(reviewsId.get(i).getIdReview(),reviews.get(i).getReviewText(),reviews.get(i).getPublishingDate(),reviews.get(i).getProduct(),reviews.get(i).getFunFact(),reviews.get(i).getRating(),reviews.get(i).getUser());
            list.add(r);
        }
        return Optional.of(list);
    }


    @Override
    public Optional<Review> save(Review review) {
        String funFact = review.getFunFact().replaceAll("[\"']", "");
        String cypherQuery = "CREATE (n:Neo4jReview {funFact : '" + funFact + "' , approvalStatus:'" + review.getApprovalStatus() + "' ,reviewText:'" + review.getReviewText() + "'" +
                " ,report : '"+review.getReport()+"' , publishingDate : '"+review.getPublishingDate()+"' , funFact: '"+review.getFunFact()+"' , isPublished : '"+false+"' , approvedBy : '"+review.getApprovedBy()+"'}) " +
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

        String cypherQueryProd = "MATCH (p:Neo4jProduct {sku:'"+review.getProduct().getSku()+"'}) return p";
        List<Neo4jProduct> product = neo4jTemplate.findAll(cypherQueryProd, Neo4jProduct.class);
        Product prod = new Product(product.get(0).getSku(),product.get(0).getDesignation(),product.get(0).getDescription());

        String cypherQueryUser = "MATCH (p:Neo4jUser {username:'"+review.getUser().getUsername()+"'}) return p";
        List<Neo4jUser> userList = neo4jTemplate.findAll(cypherQueryUser, Neo4jUser.class);
        User user = new User(userList.get(0).getUsername(),userList.get(0).getUsername(),userList.get(0).getPassword(),userList.get(0).getFullName(),userList.get(0).getNif(),userList.get(0).getMorada());

        Neo4jReview neo4jrev = reviews.get(0);
        neo4jrev.setProduct(prod);
        neo4jrev.setRating(new Rating(1.0));
        neo4jrev.setUser(user);
        Review r = neo4jrev.toDomain();

        return Optional.ofNullable(r);
    }

    @Override
    public Optional<Review> findById(String id) {
        String cypherQuery = "MATCH (n:Neo4jReview) WHERE ID(n) ="+ id +" RETURN n";
        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        if(reviews.isEmpty())
        {
            System.out.println("Não encontrei a review");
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

    @Override
    public Optional<Review> addAccept(String reviewId , String userId) {
        String getUsers = "MATCH (r:Neo4jReview) WHERE ID(r)= "+reviewId+ " RETURN r";
        List<Neo4jReview> reviewsUser = neo4jTemplate.findAll(getUsers, Neo4jReview.class);
        String cypherQuery = "";
        String publishReview  = "";
        String names = "";
        String[] usersArray;
        if(reviewsUser.isEmpty()) return Optional.empty();

        if(reviewsUser.get(0).getApprovedBy().isEmpty() || reviewsUser.get(0).getApprovedBy().equalsIgnoreCase("null"))
        {
            names = userId + ";";
            cypherQuery = "MATCH (r:Neo4jReview) WHERE ID(r)= "+reviewId+ " SET r.approvedBy = '"+names+"' RETURN r ";
        }else
        {
            names = reviewsUser.get(0).getApprovedBy() + userId + ";";
            usersArray = names.split(";");
            Set<String> uniqueNamesSet = new HashSet<>(Arrays.asList(usersArray));

            if (usersArray.length != uniqueNamesSet.size()) {
                return null;
            }
            cypherQuery = "MATCH (r:Neo4jReview) WHERE ID(r)= "+reviewId+ " SET r.approvedBy = '"+names+"' RETURN r";
        }
        usersArray = names.split(";");
        if(usersArray.length >= 2)
        {
            String publishStatus = "true";
            publishReview = "MATCH (r:Neo4jReview) WHERE ID(r)= "+reviewId+ " SET r.isPublished = '"+publishStatus+"' RETURN r";
            List<Neo4jReview> publishReviews = neo4jTemplate.findAll(publishReview, Neo4jReview.class);
        }

        List<Neo4jReview> reviews = neo4jTemplate.findAll(cypherQuery, Neo4jReview.class);
        if(reviews.isEmpty())
        {
            return Optional.empty();
        }
        Review r = new Review(reviews.get(0).getIdReview(),reviews.get(0).getReviewText(),reviews.get(0).getPublishingDate(),reviews.get(0).getProduct(),reviews.get(0).getFunFact(),reviews.get(0).getRating(),reviews.get(0).getUser());
        return Optional.of(r);
    }
}
