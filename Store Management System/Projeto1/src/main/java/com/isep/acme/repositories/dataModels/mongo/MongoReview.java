package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Document(collection = "reviews")
public class MongoReview {

    @Id
    private String idReview;

    private long version;

    @NotNull
    private String approvalStatus;

    @NotNull
    private String reviewText;


    private List<MongoVote> upVoteMongo;


    private List<MongoVote> downVoteMongo;


    private String report;

    @NotNull
    private LocalDate publishingDate;

    @NotNull
    private String funFact;


    private String productSku;

    private String userUsername;

    private Double rating;

    protected MongoReview(){}

    public MongoReview(final String idReview, final long version, final String approvalStatus, final String reviewText, final LocalDate publishingDate, final String funFact) {
        System.out.println("1");
        this.idReview = Objects.requireNonNull(idReview);
        this.version = Objects.requireNonNull(version);
        setApprovalStatus(approvalStatus);
        setReviewText(reviewText);
        setPublishingDate(publishingDate);
        setFunFact(funFact);
    }

    public MongoReview(final String idReview, final long version, final String approvalStatus, final  String reviewText, final List<MongoVote> upVote, final List<MongoVote> downVote, final String report, final LocalDate publishingDate, final String funFact, String product, double rating, String user) {
        this(idReview, version, approvalStatus, reviewText, publishingDate, funFact);

        System.out.println("2");
        setUpVote(upVote);
        setDownVote(downVote);
        setReport(report);
        setProduct(product);
        setRating(rating);
        setUser(user);

    }

    public MongoReview(final String reviewText, LocalDate publishingDate, String product, String funFact, double rating, String user) {
        System.out.println("3");
        setReviewText(reviewText);
        setProduct(product);
        setPublishingDate(publishingDate);
        setApprovalStatus("pending");
        setFunFact(funFact);
        setRating(rating);
        setUser(user);
        this.upVoteMongo = new ArrayList<>();
        this.downVoteMongo = new ArrayList<>();
    }

    public String getIdReview() {
        return idReview;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public Boolean setApprovalStatus(String approvalStatus) {

        if( approvalStatus.equalsIgnoreCase("pending") ||
                approvalStatus.equalsIgnoreCase("approved") ||
                approvalStatus.equalsIgnoreCase("rejected")) {

            this.approvalStatus = approvalStatus;
            return true;
        }
        return false;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        if (reviewText == null || reviewText.isBlank()) {
            throw new IllegalArgumentException("Review Text is a mandatory attribute of Review.");
        }
        if (reviewText.length() > 2048) {
            throw new IllegalArgumentException("Review Text must not be greater than 2048 characters.");
        }

        this.reviewText = reviewText;
    }

    public void setReport(String report) {
        if (report.length() > 2048) {
            throw new IllegalArgumentException("Report must not be greater than 2048 characters.");
        }
        this.report = report;
    }

    public LocalDate getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(LocalDate publishingDate) {
        this.publishingDate = publishingDate;
    }

    public long getVersion() {
        return version;
    }

    public String getFunFact() {
        return funFact;
    }

    public void setFunFact(String funFact) {
        this.funFact = funFact;
    }

    public void setProduct(String productSku) {
        this.productSku = productSku;
    }

    public String getProduct() {
        return productSku;
    }

    public String getUser() {
        return userUsername;
    }

    public void setUser(String user) {
        this.userUsername = user;
    }

    public double getRating() {
        if(rating == null) {
            return 0.0;
        }
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public List<MongoVote> getUpVote() {
        return upVoteMongo;
    }

    public void setUpVote(List<MongoVote> upVote) {
        this.upVoteMongo = upVote;
    }

    public List<MongoVote> getDownVote() {
        return downVoteMongo;
    }

    public void setDownVote(List<MongoVote> downVote) {
        this.downVoteMongo = downVote;
    }

    public boolean addUpVote(MongoVote upVote) {

        if( !this.approvalStatus.equals("approved"))
            return false;

        if(!this.upVoteMongo.contains(upVote)){
            this.upVoteMongo.add(upVote);
            return true;
        }
        return false;
    }

    public boolean addDownVote(MongoVote downVote) {

        if( !this.approvalStatus.equals( "approved") )
            return false;

        if(!this.downVoteMongo.contains(downVote)){
            this.downVoteMongo.add(downVote);
            return true;
        }
        return false;
    }

    public MongoReview(Review review){
        this.idReview = review.getIdReview();
        setApprovalStatus(review.getApprovalStatus());
        setReviewText(review.getReviewText());
        setPublishingDate(review.getPublishingDate());
        setFunFact(review.getFunFact());
        this.upVoteMongo = new ArrayList<>();
        this.downVoteMongo = new ArrayList<>();
        for(Vote v: review.getUpVote()){
            addUpVote(new MongoVote(v.getVote(),v.getUserID()));
        }
        for(Vote v: review.getDownVote()){
            addDownVote(new MongoVote(v.getVote(),v.getUserID()));
        }
        setProduct(review.getProduct().getSku());
        setRating(review.getRating().getRate());
        setUser((review.getUser().getUsername()));
    }

    public Review toDomain(){
        Review r = new Review(this.idReview,this.reviewText, this.publishingDate, new Product(productSku), this.funFact, new Rating(rating) ,new User(userUsername,"frferfefe"));
        r.setApprovalStatus(this.approvalStatus);
        if (this.upVoteMongo!=null) {
            for (MongoVote vm : this.upVoteMongo) {
                r.addUpVote(new Vote(vm.getVote(), vm.getUserID()));
            }
        }
        if (this.downVoteMongo !=null) {
            for (MongoVote vm : this.downVoteMongo) {
                r.addDownVote(new Vote(vm.getVote(), vm.getUserID()));
            }
        }
        return r;
    }

    @Override
    public String toString() {
        return "MongoReview{" +
                "idReview='" + idReview + '\'' +
                ", version=" + version +
                ", approvalStatus='" + approvalStatus + '\'' +
                ", reviewText='" + reviewText + '\'' +
                ", upVoteMongo=" + upVoteMongo +
                ", downVoteMongo=" + downVoteMongo +
                ", report='" + report + '\'' +
                ", publishingDate=" + publishingDate +
                ", funFact='" + funFact + '\'' +
                ", productSku='" + productSku + '\'' +
                ", userUsername='" + userUsername + '\'' +
                ", rating=" + rating +
                '}';
    }
}
