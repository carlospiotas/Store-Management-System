package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.Vote;

import java.util.Objects;

public class MongoVote {
    private String vote;
    private String userID;


    protected MongoVote() {

    }

    public MongoVote(String vote, String userID) {
        this.vote = vote;
        this.userID = userID;
    }

    public String getVote() {
        return vote;
    }

    public void setVote(String vote) {
        this.vote = vote;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MongoVote vote1 = (MongoVote) o;
        return vote.equals(vote1.getVote()) && userID.equals(vote1.getUserID());
    }

    @Override
    public int hashCode() {
        return Objects.hash(vote, userID);
    }
}
