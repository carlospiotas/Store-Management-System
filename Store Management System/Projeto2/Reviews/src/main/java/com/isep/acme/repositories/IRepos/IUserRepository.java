package com.isep.acme.repositories.IRepos;

import com.isep.acme.controllers.ResourceNotFoundException;
import com.isep.acme.model.User;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;

import java.util.Optional;

public interface IUserRepository {

    User save(User entity);

    Optional<User> findById(String userId);

    Optional<User> findByUsername(String username);
}
