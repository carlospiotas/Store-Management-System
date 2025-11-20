package com.isep.acme.services;

import com.isep.acme.controllers.ResourceNotFoundException;
import java.lang.IllegalArgumentException;

import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.repositories.IRepos.IReviewRepository;
import com.isep.acme.repositories.IRepos.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.isep.acme.model.*;

import com.isep.acme.repositories.ReviewRepository;
import com.isep.acme.repositories.ProductRepository;
import com.isep.acme.repositories.UserRepository;

import java.lang.reflect.Constructor;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    IReviewRepository repository;

    @Autowired
    IProductRepository pRepository;

    @Autowired
    IUserRepository uRepository;

    @Autowired
    UserService userService;

    @Autowired
    RatingService ratingService;

    @Autowired
    RestService restService;

    @Value("${algorithm.review}")
    private String recomendationAlgorithm;

    @Override
    public Iterable<Review> getAll() {
        return repository.findAll().get();
    }

    @Override
    public ReviewDTO create(final CreateReviewDTO createReviewDTO, String sku) {
        final Optional<Product> product = pRepository.findBySku(sku);

        if(product.isEmpty()) return null;

        final var user = userService.getUserByUsername(createReviewDTO.getUserID());
        if(user.isEmpty()) return null;

        Rating rating = null;
        Optional<Rating> r = ratingService.findByRate(createReviewDTO.getRating());
        if(r.isPresent()) {
            rating = r.get();
        }

        LocalDate date = LocalDate.now();

        String funfact = restService.getFunFact(date);

        if (funfact == null) return null;
        Review review = new Review(createReviewDTO.getReviewText(), date.toString(), product.get(), funfact, rating, user.get());
        review = repository.save(review).get();
        if (review == null) return null;

        return ReviewMapper.toDto(review);
    }

    @Override
    public List<ReviewDTO> getReviewsOfProduct(String sku, String status) {

        Optional<Product> product = pRepository.findBySku(sku);
        if( product.isEmpty() ) return null;

        Optional<List<Review>> r = repository.findByProductIdStatus(product.get(), status);

        if (r.isEmpty()) return null;

        return ReviewMapper.toDtoList(r.get());
    }

    @Override
    public boolean addVoteToReview(String reviewID, VoteReviewDTO voteReviewDTO) {

        Optional<Review> review = this.repository.findById(reviewID);

        if (review.isEmpty()) return false;

        Vote vote = new Vote(voteReviewDTO.getVote(), voteReviewDTO.getUserID());
        if (voteReviewDTO.getVote().equalsIgnoreCase("upVote")) {
            boolean added = review.get().addUpVote(vote);
            if (added) {
                Review reviewUpdated = this.repository.save(review.get()).get();
                return reviewUpdated != null;
            }
        } else if (voteReviewDTO.getVote().equalsIgnoreCase("downVote")) {
            boolean added = review.get().addDownVote(vote);
            if (added) {
                Review reviewUpdated = this.repository.save(review.get()).get();
                return reviewUpdated != null;
            }
        }
        return false;
    }

    @Override
    public Double getWeightedAverage(Product product){

        Optional<List<Review>> r = repository.findByProductId(product);

        if (r.isEmpty()) return 0.0;

        double sum = 0;

        for (Review rev: r.get()) {
            Rating rate = rev.getRating();

            if (rate != null){
                sum += rate.getRate();
            }
        }

        return sum/r.get().size();
    }

    @Override
    public Boolean DeleteReview(String reviewId)  {

        Optional<Review> rev = repository.findById(reviewId);

        if (rev.isEmpty()){
            return null;
        }
        Review r = rev.get();

        if (r.getUpVote().isEmpty() && r.getDownVote().isEmpty()) {
            repository.delete(r);
            return true;
        }
        return false;
    }

    @Override
    public List<ReviewDTO> findPendingReview(){

        Optional<List<Review>> r = repository.findPendingReviews();

        if(r.isEmpty()){
            return null;
        }

        return ReviewMapper.toDtoList(r.get());
    }

    @Override
    public ReviewDTO moderateReview(String reviewID, String approved) throws ResourceNotFoundException, IllegalArgumentException {
        Optional<Review> r = repository.findById(reviewID);

        if(r.isEmpty()){
            throw new ResourceNotFoundException("Review not found");
        }

        Boolean ap = r.get().setApprovalStatus(approved);

        if(!ap) {
            throw new IllegalArgumentException("Invalid status value");
        }

        Review review = repository.save(r.get()).get();

        return ReviewMapper.toDto(review);
    }


    @Override
    public List<ReviewDTO> findReviewsByUser(String userID) {

        final Optional<User> user = uRepository.findById(userID);

        if(user.isEmpty()) return null;

        Optional<List<Review>> r = repository.findByUserId(user.get());

        System.out.println(r);

        if (r.isEmpty()) return null;


        System.out.println(r.isEmpty());

        return ReviewMapper.toDtoList(r.get());
    }

    @Override
    public List<ReviewDTO> getReviewsOrganized() {
        Optional<List<Review>> r = repository.getReviews();

        if(r.isEmpty()){
            return null;
        }

        try {
            // Carrega a classe usando o ClassLoader
            Class<?> clazz = Class.forName(recomendationAlgorithm);

            // Obtém o construtor padrão da classe
            Constructor<?> constructor = clazz.getConstructor();

            // Instancia a classe
            IRecomendationReviews instance = (IRecomendationReviews) constructor.newInstance();
            return ReviewMapper.toDtoList(instance.organizeReviews(r.get()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<ReviewDTO> getReviewsPublished() {
        Optional<List<Review>> r = repository.getReviewsPublished();

        if(r.isEmpty()){
            return null;
        }

        return ReviewMapper.toDtoList(r.get());
    }

    @Override
    public ReviewDTO addAccept(String reviewId, String userID)
    {
        boolean reviewRecommended = false;

        final Optional<Review> reviewToUpdate = repository.findById(reviewId);
        if(reviewToUpdate.isEmpty())
        {
            return null;
        }

        List<ReviewDTO> reviewsOrganized = getReviewsOrganized();
        for(int i = 0;i<reviewsOrganized.size();i++)
        {
            if(reviewsOrganized.get(i).getIdReview().equalsIgnoreCase(reviewId))
            {
                reviewRecommended = true;
                break;
            }
        }
        if(!reviewRecommended)
        {
            return null;
        }
        final Optional<Review> reviewAdded = repository.addAccept(reviewId,userID);
        return ReviewMapper.toDto(reviewAdded.get());
    }

}
