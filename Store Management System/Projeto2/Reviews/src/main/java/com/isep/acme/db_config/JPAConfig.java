package com.isep.acme.db_config;

import com.isep.acme.repositories.IRepos.*;
import com.isep.acme.repositories.JpaRepository.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("JPA")
public class JPAConfig {

    @Bean
    @Primary
    public IProductRepository mongoProductRepository(){
        return new JPAProductRepository();
    }

    @Bean
    @Primary
    public IUserRepository mongoUserRepository(){
        return new JPAUserRepository();
    }

    @Bean
    @Primary
    public IRatingRepository mongoRatingRepository(){
        return new JPARatingRepository();
    }

    @Bean
    @Primary
    public IReviewRepository mongoReviewRepository(){
        return new JPAReviewRepository();
    }

    @Bean
    @Primary
    public IAggregatedRatingRepository mongoAggregatedRatingRepository(){
        return new JPAAggregatedRatingRepository();
    }
}
