package com.isep.acme.db_config;

import com.isep.acme.repositories.IRepos.*;
import com.isep.acme.repositories.Neo4jRepository.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("Neo4j")
public class Neo4jConfig {

    @Bean
    @Primary
    public IProductRepository Neo4jProductRepository(){
        return new Neo4jProductRepository();
    }

    @Bean
    @Primary
    public IUserRepository Neo4jUserRepository(){
        return new Neo4jUserRepository();
    }

    @Bean
    @Primary
    public IRatingRepository Neo4jRatingRepository(){return new Neo4jRatingRepository();}

    @Bean
    @Primary
    public IReviewRepository Neo4jReviewRepository(){
        return new Neo4jReviewRepository();
    }

    @Bean
    @Primary
    public IAggregatedRatingRepository Neo4jAggregatedRatingRepository(){
        return new Neo4jAggregatedRatingRepository();
    }
}

