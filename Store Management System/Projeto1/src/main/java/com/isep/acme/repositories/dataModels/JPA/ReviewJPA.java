package com.isep.acme.repositories.dataModels.JPA;

import com.isep.acme.model.*;
import com.isep.acme.repositories.dataModels.mongo.MongoVote;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class ReviewJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idReview;

    @Version
    private long version;

    @Column(nullable = false)
    private String approvalStatus;

    @Column(nullable = false)
    private String reviewText;

    @ElementCollection
    @Column(nullable = true)
    private List<VoteJPA> upVote;

    @ElementCollection
    @Column(nullable = true)
    private List<VoteJPA> downVote;

    @Column(nullable = true)
    private String report;

    @Column(nullable = false)
    private LocalDate publishingDate;

    @Column(nullable = false)
    private String funFact;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductJPA product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserJPA user;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, optional = true)
    private RatingJPA rating;

    protected ReviewJPA(){}

    public ReviewJPA(final Long idReview, final long version, final String approvalStatus, final String reviewText, final LocalDate publishingDate, final String funFact) {
        this.idReview = Objects.requireNonNull(idReview);
        this.version = Objects.requireNonNull(version);
        setApprovalStatus(approvalStatus);
        setReviewText(reviewText);
        setPublishingDate(publishingDate);
        setFunFact(funFact);
    }

    public ReviewJPA(final Long idReview, final long version, final String approvalStatus, final  String reviewText, final List<VoteJPA> upVote, final List<VoteJPA> downVote, final String report, final LocalDate publishingDate, final String funFact, ProductJPA product, RatingJPA rating, UserJPA user) {
        this(idReview, version, approvalStatus, reviewText, publishingDate, funFact);

        setUpVote(upVote);
        setDownVote(downVote);
        setReport(report);
        setProduct(product);
        setRating(rating);
        setUser(user);

    }

    public ReviewJPA(Review review){
        setApprovalStatus(review.getApprovalStatus());
        setReviewText(review.getReviewText());
        setPublishingDate(review.getPublishingDate());
        setFunFact(review.getFunFact());
        this.upVote = new ArrayList<>();
        this.downVote = new ArrayList<>();
        for(Vote v: review.getUpVote()){
            addUpVote(new VoteJPA(v.getVote(),v.getUserID()));
        }
        for(Vote v: review.getDownVote()){
            addDownVote(new VoteJPA(v.getVote(),v.getUserID().toString()));
        }
        setProduct(new ProductJPA(review.getProduct(),review.getProduct().getProductID()));
        setRating(new RatingJPA(review.getRating(),review.getRating().getID()));
        setUser(new UserJPA(review.getUser(),review.getUser().getUserId()));
    }

    public ReviewJPA(final String reviewText, LocalDate publishingDate, ProductJPA product, String funFact, RatingJPA rating, UserJPA user) {
        setReviewText(reviewText);
        setProduct(product);
        setPublishingDate(publishingDate);
        setApprovalStatus("pending");
        setFunFact(funFact);
        setRating(rating);
        setUser(user);
        this.upVote = new ArrayList<>();
        this.downVote = new ArrayList<>();
    }

    public Long getIdReview() {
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

    public void setProduct(ProductJPA product) {
        this.product = product;
    }

    public ProductJPA getProduct() {
        return product;
    }

    public UserJPA getUser() {
        return user;
    }

    public void setUser(UserJPA user) {
        this.user = user;
    }

    public RatingJPA getRating() {
        if(rating == null) {
            return new RatingJPA(0.0);
        }
        return rating;
    }

    public void setRating(RatingJPA rating) {
        this.rating = rating;
    }

    public List<VoteJPA> getUpVote() {
        return upVote;
    }

    public void setUpVote(List<VoteJPA> upVote) {
        this.upVote = upVote;
    }

    public void setUpVoteModel(List<Vote> upVote) {
        List<VoteJPA>list = new ArrayList<>();
        for (Vote vote:upVote) {
            list.add( new VoteJPA(vote.getVote(),vote.getUserID()));
        }
        setUpVote(list);
    }

    public List<VoteJPA> getDownVote() {
        return downVote;
    }

    public void setDownVote(List<VoteJPA> downVote) {
        this.downVote = downVote;
    }

    public void setDownVoteModel(List<Vote> downVote) {
        List<VoteJPA>list = new ArrayList<>();
        for (Vote vote: downVote) {
            list.add( new VoteJPA(vote.getVote(),vote.getUserID()));
        }
        setDownVote(list);
    }

    public boolean addUpVote(VoteJPA upVote) {

        if( !this.approvalStatus.equals("approved"))
            return false;

        if(!this.upVote.contains(upVote)){
            this.upVote.add(upVote);
            return true;
        }
        return false;
    }

    public boolean addDownVote(VoteJPA downVote) {

        if( !this.approvalStatus.equals( "approved") )
            return false;

        if(!this.downVote.contains(downVote)){
            this.downVote.add(downVote);
            return true;
        }
        return false;
    }

    public Review toModel(){
        Review review = new Review(this.idReview.toString(),this.reviewText, this.publishingDate, this.product.toModel(), this.funFact, this.rating.toModel(),this.user.toModel());
        review.setApprovalStatus(approvalStatus);
        if (this.upVote!=null) {
            for (VoteJPA vm : this.upVote) {
                review.addUpVote(new Vote(vm.getVote(), vm.getUserID()));
            }
        }
        if (this.downVote !=null) {
            for (VoteJPA vm : this.downVote) {
                review.addDownVote(new Vote(vm.getVote(), vm.getUserID()));
            }
        }
        return review;
    }

    @Override
    public String toString() {
        return "ReviewJPA{" +
                "idReview=" + idReview +
                ", version=" + version +
                ", approvalStatus='" + approvalStatus + '\'' +
                ", reviewText='" + reviewText + '\'' +
                ", upVote=" + upVote +
                ", downVote=" + downVote +
                ", report='" + report + '\'' +
                ", publishingDate=" + publishingDate +
                ", funFact='" + funFact + '\'' +
                ", product=" + product +
                ", user=" + user +
                ", rating=" + rating +
                '}';
    }
}
