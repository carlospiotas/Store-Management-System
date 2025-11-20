package com.isep.acme.repositories.dataModels.JPA;

import javax.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class VoteJPA {
    private String vote;
    private String userID;


    protected VoteJPA() {

    }

    public VoteJPA(String vote, String userID) {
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
        VoteJPA vote1 = (VoteJPA) o;
        return vote.equals(vote1.vote) && userID.equals(vote1.userID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vote, userID);
    }
}
