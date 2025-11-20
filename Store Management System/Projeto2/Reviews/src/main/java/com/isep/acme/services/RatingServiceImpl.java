package com.isep.acme.services;

import com.isep.acme.repositories.IRepos.IRatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.isep.acme.model.Rating;
import com.isep.acme.repositories.RatingRepository;

import java.util.Optional;

@Service
public class RatingServiceImpl implements RatingService{

    @Autowired
    IRatingRepository repository;

    public Optional<Rating> findByRate(Double rate){
        return repository.findByRate(rate);
    }

}
