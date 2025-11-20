package com.isep.acme.repositories.Neo4jRepository;

import com.isep.acme.model.Rating;
import com.isep.acme.repositories.IRepos.IRatingRepository;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.List;
import java.util.Optional;

public class Neo4jRatingRepository implements IRatingRepository {

    @Autowired
    private Neo4jTemplate neo4jTemplate;

    @Override
    public Optional<Rating> findByRate(Double rate) {
        String cypherQuery = "MATCH (r:Neo4jRating {rate:"+rate+"}) return r";
        List<Neo4jRating> ratings = neo4jTemplate.findAll(cypherQuery, Neo4jRating.class);
        if(!ratings.isEmpty())
        {
            return Optional.of(new Rating(ratings.get(0).getRate()));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Rating> save(Rating rating) {
        String cypherQuery = "CREATE (n:Neo4jRating {rate: "+rating.getRate()+"}) return n";
        List<Neo4jRating> ratings = neo4jTemplate.findAll(cypherQuery, Neo4jRating.class);
        if(!ratings.isEmpty())
        {
            return Optional.of(ratings.get(0).toDomain());
        }
        return Optional.empty();
    }
}
