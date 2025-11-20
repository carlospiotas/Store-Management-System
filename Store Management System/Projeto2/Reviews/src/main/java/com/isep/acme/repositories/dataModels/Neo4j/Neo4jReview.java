package com.isep.acme.repositories.dataModels.Neo4j;

import com.isep.acme.model.*;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Node
public class Neo4jReview {

    @Id
    private String id;

    private long version;

    @Property(name = "approvalStatus")
    private String approvalStatus;
    @Property(name = "reviewText")
    private String reviewText;

    @Relationship(type = "UpVote", direction = Relationship.Direction.OUTGOING)
    private List<Neo4jVote> Neo4jUpVote;
    @Relationship(type = "DownVote", direction = Relationship.Direction.OUTGOING)
    private List<Neo4jVote> Neo4jDownVote;
    @Property(name = "report")
    private String report;
    @Property(name = "publishingDate")
    private String publishingDate;
    @Property(name = "funFact")
    private String funFact;
    @Relationship(type = "Product", direction = Relationship.Direction.OUTGOING)
    private Product product;
    @Relationship(type = "User", direction = Relationship.Direction.OUTGOING)
    private User user;

    @Relationship(type = "Rating", direction = Relationship.Direction.OUTGOING)
    private Rating rating;


    @Property(name = "approvedBy")
    private String approvedBy;

    @Property(name = "isPublished")
    private String isPublished;



    protected Neo4jReview(){}

    public Neo4jReview(final String idReview, final long version, final String approvalStatus, final String reviewText, final String publishingDate, final String funFact) {
        this.id = Objects.requireNonNull(idReview);
        this.version = Objects.requireNonNull(version);
        setApprovalStatus(approvalStatus);
        setReviewText(reviewText);
        setPublishingDate(publishingDate);
        setFunFact(funFact);
    }

    public Neo4jReview(final String idReview, final long version, final String approvalStatus, final String reviewText, final String publishingDate, final String funFact, final String approvedBy , final String isPublished) {
        this.id = Objects.requireNonNull(idReview);
        this.version = Objects.requireNonNull(version);
        setApprovalStatus(approvalStatus);
        setReviewText(reviewText);
        setPublishingDate(publishingDate);
        setFunFact(funFact);
        setApprovedBy(approvedBy);
        setPublished(isPublished);
    }

    public Neo4jReview(final String idReview, final long version, final String approvalStatus, final  String reviewText, final List<Neo4jVote> upVote, final List<Neo4jVote> downVote, final String report, final String publishingDate, final String funFact, Product product, Rating rating, User user) {
        this(idReview, version, approvalStatus, reviewText, publishingDate, funFact);

        setUpVote(upVote);
        setDownVote(downVote);
        setReport(report);
        setProduct(product);
        setRating(rating);
        setUser(user);

    }

    public Neo4jReview(final String reviewText, String publishingDate, Product product, String funFact, Rating rating, User user) {
        setReviewText(reviewText);
        setProduct(product);
        setPublishingDate(publishingDate);
        setApprovalStatus("pending");
        setFunFact(funFact);
        setRating(rating);
        setUser(user);
        this.Neo4jUpVote = new ArrayList<>();
        this.Neo4jDownVote = new ArrayList<>();
    }

    public Neo4jReview(final String reviewText, String publishingDate, Product product, String funFact, Rating rating, User user , final String approvedBy , final boolean isPublished) {
        setReviewText(reviewText);
        setProduct(product);
        setPublishingDate(publishingDate);
        setApprovalStatus("pending");
        setFunFact(funFact);
        setRating(rating);
        setUser(user);
        setPublished("false");
        setApprovedBy(approvedBy);
        this.Neo4jUpVote = new ArrayList<>();
        this.Neo4jDownVote = new ArrayList<>();
    }

    public Neo4jReview(Review review){
        setIdReview(review.getIdReview());
        setApprovalStatus(review.getApprovalStatus());
        setReviewText(review.getReviewText());
        setPublishingDate(review.getPublishingDate());
        setFunFact(review.getFunFact());
        this.Neo4jUpVote = new ArrayList<>();
        this.Neo4jDownVote = new ArrayList<>();
        for(Vote v: review.getUpVote()){
            addUpVote(new Neo4jVote(v.getVote(),v.getUserID()));
        }
        for(Vote v: review.getDownVote()){
            addDownVote(new Neo4jVote(v.getVote(),v.getUserID()));
        }
        setProduct(review.getProduct());
        setRating(review.getRating());
        setUser((review.getUser()));
    }

    public Review toDomain(){
        Review r = new Review(this.id,this.reviewText, this.publishingDate, new Product(product.getSku()), this.funFact, new Rating(rating.getRate()) ,new User(user.getUsername(),"ReviewsPass"));
        r.setApprovalStatus(this.approvalStatus);
        if (this.Neo4jUpVote!=null) {
            for (Neo4jVote nv : this.Neo4jUpVote) {
                r.addUpVote(new Vote(nv.getVote(), nv.getUserID()));
            }
        }
        if (this.Neo4jDownVote !=null) {
            for (Neo4jVote nv : this.Neo4jDownVote) {
                r.addDownVote(new Vote(nv.getVote(), nv.getUserID()));
            }
        }
        return r;
    }

    public String getIdReview() {
        return id;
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

    public String getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(String publishingDate) {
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

    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Rating getRating() {
        if(rating == null) {
            return new Rating(0.0);
        }
        return rating;
    }

    public void setRating(Rating rating) {
        this.rating = rating;
    }

    public List<Neo4jVote> getUpVote() {
        return Neo4jUpVote;
    }

    public void setUpVote(List<Neo4jVote> upVote) {
        this.Neo4jUpVote = upVote;
    }

    public List<Neo4jVote> getDownVote() {
        return Neo4jDownVote;
    }

    public void setDownVote(List<Neo4jVote> downVote) {
        this.Neo4jDownVote = downVote;
    }

    public void setIdReview(String idReview) {
        this.id = idReview;
    }

    public boolean addUpVote(Neo4jVote upVote) {

        if( !this.approvalStatus.equals("approved"))
            return false;

        if(!this.Neo4jUpVote.contains(upVote)){
            this.Neo4jUpVote.add(upVote);
            return true;
        }
        return false;
    }

    public boolean addDownVote(Neo4jVote downVote) {

        if( !this.approvalStatus.equals( "approved") )
            return false;

        if(!this.Neo4jDownVote.contains(downVote)){
            this.Neo4jDownVote.add(downVote);
            return true;
        }
        return false;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String isPublished() {
        return isPublished;
    }

    public void setPublished(String published) {
        isPublished = published;
    }


    @Override
    public String toString() {
        return "Review{" +
                "idReview='" + id + '\'' +
                ", version=" + version +
                ", approvalStatus='" + approvalStatus + '\'' +
                ", reviewText='" + reviewText + '\'' +
                ", upVote=" + Neo4jUpVote +
                ", downVote=" + Neo4jDownVote +
                ", report='" + report + '\'' +
                ", publishingDate=" + publishingDate +
                ", funFact='" + funFact + '\'' +
                ", product=" + product +
                ", user=" + user +
                ", rating=" + rating +
                '}';
    }

}
