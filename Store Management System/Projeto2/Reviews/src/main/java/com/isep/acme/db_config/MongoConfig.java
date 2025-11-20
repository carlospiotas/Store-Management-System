package com.isep.acme.db_config;

import com.isep.acme.repositories.IRepos.*;
import com.isep.acme.repositories.MongoRepository.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("mongo")
public class MongoConfig {

    @Bean
    @Primary
    public IProductRepository mongoProductRepository(){
        return new MongoProductRepository();
    }

    @Bean
    @Primary
    public IUserRepository mongoUserRepository(){
        return new MongoUserRepository();
    }

    @Bean
    @Primary
    public IRatingRepository mongoRatingRepository(){
        return new MongoRatingRepository();
    }

    @Bean
    @Primary
    public IReviewRepository mongoReviewRepository(){
        return new MongoReviewRepository();
    }

    @Bean
    @Primary
    public IAggregatedRatingRepository mongoAggregatedRatingRepository(){
        return new MongoAggregatedRatingRepository();
    }
}
