package com.isep.acme.repositories.IRepos;

import com.isep.acme.model.Rating;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface IRatingRepository {

    Optional<Rating> findByRate(Double rate);

    Optional<Rating> save(Rating rating);

}
