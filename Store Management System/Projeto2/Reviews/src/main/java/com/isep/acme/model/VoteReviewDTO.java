package com.isep.acme.model;

public class VoteReviewDTO {

    private String userID;
    private String vote;


    public VoteReviewDTO(String userID, String vote) {
        this.userID = userID;
        this.vote = vote;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getVote() {
        return vote;
    }

    public void setVote(String vote) {
        this.vote = vote;
    }
}