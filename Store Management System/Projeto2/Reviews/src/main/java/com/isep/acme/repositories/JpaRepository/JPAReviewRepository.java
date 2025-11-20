package com.isep.acme.repositories.JpaRepository;

import com.isep.acme.model.Product;
import com.isep.acme.model.Review;
import com.isep.acme.model.User;
import com.isep.acme.model.Vote;
import com.isep.acme.repositories.IRepos.IReviewRepository;
import com.isep.acme.repositories.dataModels.JPA.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JPAReviewRepository implements IReviewRepository {

    @Autowired
    @PersistenceContext
    EntityManager em;

    @Transactional
    @Override
    public Optional<List<Review>> findByProductId(Product product) {
        try {
            ProductJPA pj = em.find(ProductJPA.class, Long.parseLong(product.getProductID()));
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.product=:product");
            query.setParameter("product", pj);
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    public Optional<List<Review>> findPendingReviews() {
        try {
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.approvalStatus=:status");
            query.setParameter("status", "pending");
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    public Optional<List<Review>> findActiveReviews() {
        try {
            Query query = em.createQuery("SELECT r FROM Review r WHERE r.approvalStatus='approved'");
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Transactional
    @Override
    public Optional<List<Review>> findByProductIdStatus(Product product, String status) {
        try {
            ProductJPA pj = em.find(ProductJPA.class, Long.parseLong(product.getProductID()));
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.product=:product AND r.approvalStatus=:status");
            query.setParameter("product", pj);
            query.setParameter("status", status);
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Transactional
    @Override
    public Optional<List<Review>> findByUserId(User user) {
        try {
            UserJPA uj = em.find(UserJPA.class, Long.parseLong(user.getUserId()));
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.user=:user");
            query.setParameter("user", uj);
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    public Optional<List<Review>> getReviews() {
        try {
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.approvalStatus='approved' ORDER BY r.upVote.size DESC");
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }


    @Override
    public Optional<List<Review>> findAll() {
        try {
            Query query = em.createQuery("SELECT r FROM Review r ");
            List<ReviewJPA> pjl = (List<ReviewJPA>) query.getResultList();
            List<Review> rl = new ArrayList<>();
            for (ReviewJPA pjpa : pjl) {
                rl.add(pjpa.toModel());
            }
            return Optional.of(rl);
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public Optional<Review> save(Review review) {
        ReviewJPA rj;
        if (review.getIdReview() == null) {
            rj = new ReviewJPA(review);
        }else {
            rj = em.find(ReviewJPA.class,Long.parseLong(review.getIdReview()));
            rj.setApprovalStatus(review.getApprovalStatus());
            rj.setUpVoteModel(review.getUpVote());
            rj.setDownVoteModel(review.getDownVote());
        }
        RatingJPA rating = rj.getRating();
        rating = em.merge(rating);
        rj.setRating(rating);
        em.persist(rj);
        em.flush();
        return Optional.ofNullable(rj.toModel());
    }

    @Override
    public Optional<Review> findById(String reviewID) {
        try {
            Query query = em.createQuery("SELECT r FROM ReviewJPA r WHERE r.idReview=:id");
            query.setParameter("id", Long.parseLong(reviewID));
            ReviewJPA rj = (ReviewJPA) query.getSingleResult();
            if (rj == null) {
                return Optional.empty();
            } else {
                return Optional.of(rj.toModel());
            }
        }catch (NoResultException e){
            return Optional.empty();
        }
    }

    @Override
    public void delete(Review r) {
        ReviewJPA rj = new ReviewJPA(r);
        em.remove(rj);
    }

    @Override
    public Optional<Review> addAccept(String reviewId , String userId) {
        return null;
    }

    public Optional<List<Review>> getReviewsPublished() {return null;}
}
