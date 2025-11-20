package com.isep.acme.repositories.IRepos;

import com.isep.acme.model.User;

import java.util.Optional;

public interface IUserRepository {

    User save(User entity);

    Optional<User> findById(String userId);

    Optional<User> findByUsername(String username);
}
