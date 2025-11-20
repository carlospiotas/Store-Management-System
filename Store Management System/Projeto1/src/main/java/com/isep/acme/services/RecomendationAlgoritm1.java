package com.isep.acme.services;

import com.isep.acme.model.Review;

import java.util.ArrayList;
import java.util.List;

public class RecomendationAlgoritm1 implements IRecomendationReviews {

    @Override
    public List<Review> organizeReviews(List<Review> reviewList) {
        double upvotes_num;
        double downvotes_num;
        double percentagem;
        List<Review> list = new ArrayList<>();
        for (Review r: reviewList) {
            upvotes_num= r.getUpVote().size();
            downvotes_num = r.getDownVote().size();
            percentagem = upvotes_num / (upvotes_num+downvotes_num);
            if (percentagem >= 0.65 && r.getUpVote().size() >=4){
                list.add(r);
            }
        }
        return list;
    }
}
