package com.isep.acme.repositories.dataModels.Neo4j;

import com.isep.acme.model.Vote;

import java.util.Objects;

public class Neo4jVote {
    private String vote;
    private String userID;


    protected Neo4jVote() {

    }

    public Neo4jVote(String vote, String userID) {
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
        Vote vote1 = (Vote) o;
        return vote.equals(vote1.getVote()) && userID.equals(vote1.getUserID());
    }

    @Override
    public int hashCode() {
        return Objects.hash(vote, userID);
    }
}
