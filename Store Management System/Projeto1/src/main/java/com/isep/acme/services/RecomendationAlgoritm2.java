package com.isep.acme.services;

import com.isep.acme.model.Review;
import com.isep.acme.model.Vote;

import java.util.ArrayList;
import java.util.List;

public class RecomendationAlgoritm2 implements IRecomendationReviews{
    @Override
    public List<Review> organizeReviews(List<Review> reviewList) {
        String username = "email1@example.com";

        List<Review> filteredList = new ArrayList<>();
        ArrayList<String> users = new ArrayList<>() ;
        users.add(username);
        boolean userExists = false;
        for(int i = 0;i< reviewList.size() ; i++)
        {
            //Get review
            Review rev = reviewList.get(i) ;
            //Get reviewUpvotes
            for(int l = 0;l<rev.getUpVote().size();l++)
            {
                Vote upVote = rev.getUpVote().get(l);
                for(int k = 0;k<users.size();k++)
                {
                    if(users.get(k).equals(upVote.getUserID()))
                    {
                        userExists = true;
                        break;
                    }
                }
                if(!userExists)
                {
                    users.add(upVote.getUserID());
                }
                userExists = false;
            }
            //Get reviewDownVotes
            for(int j = 0;j<rev.getDownVote().size();j++)
            {
                Vote downVote = rev.getDownVote().get(j);
                for(int a = 0;a<users.size();a++)
                {
                    if(users.get(a).equals(downVote.getUserID()))
                    {
                        userExists = true;
                        break;
                    }
                }
                if(!userExists)
                {
                    users.add(downVote.getUserID());
                }
                userExists = false;
            }
        }
        int votosComum = 0;
        int votosDiferentes = 0;
        //users adicionados
        for(int z = 0;z<users.size();z++)
        {

            if(!username.equals(users.get(z)))
            {
                for(int p = 0;p< reviewList.size();p++)
                {
                    //percorrer upvotes
                    for(int i = 0;i<reviewList.get(p).getUpVote().size();i++)
                    {
                        if(reviewList.get(p).getUpVote().get(i).getUserID().equals(username))
                        {
                            votosComum = votosComum + 1;
                        }else
                        {
                            votosDiferentes = votosDiferentes + 1;
                        }
                    }
                    //percorrer downvotes
                    for(int i = 0;i<reviewList.get(p).getDownVote().size();i++)
                    {
                        if(reviewList.get(p).getDownVote().get(i).getUserID().equals(username))
                        {
                            votosComum = votosComum + 1;
                        }else
                        {
                            votosDiferentes = votosDiferentes + 1;
                        }
                    }
                }
                if( votosComum >= (votosDiferentes * 2) ) //50%
                {
                    for(int b = 0;b< reviewList.size() ; b++)
                    {
                        if(reviewList.get(b).getUser().getUserId().equals(users.get(z)))
                        {
                            filteredList.add(reviewList.get(b));
                        }
                    }
                }
            }
        }
        return filteredList;
    }
}
