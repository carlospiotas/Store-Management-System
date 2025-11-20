package com.isep.acme.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.isep.acme.RabbitMQ.ReviewProducer;
import com.isep.acme.model.*;
import com.isep.acme.repositories.IRepos.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.isep.acme.repositories.UserRepository;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    @Autowired
    private final IUserRepository userRepo;
    @Autowired
    private final UserViewMapper userViewMapper;

    @Autowired
    private ReviewProducer producer;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        return userRepo.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException(String.format("User with username - %s, not found", username)));
    }

    public UserView getUser(final String userId){
        return userViewMapper.toUserView(userRepo.findById(userId).get());
    }

    public Optional<User> getUserId(String user) {
        return userRepo.findById(user);
    }

    public Optional<User> getUserByUsername(final String username){
        return Optional.of(userRepo.findByUsername(username).get());
    }

    public UserView save(User user) throws JsonProcessingException {

        producer.sendMessage(objectMapper.writeValueAsString(user),"user_create");
        return userViewMapper.toUserView(userRepo.save(user));
    }

    public void save(String user){
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = null;
        try {
            jsonNode = objectMapper.readTree(user);
            User userModel = new User(jsonNode.get("username").toString().replace("\"",""),jsonNode.get("password").toString().replace("\"",""),jsonNode.get("name").toString().replace("\"",""),jsonNode.get("nif").toString().replace("\"",""),jsonNode.get("morada").toString().replace("\"",""));
            userModel.addAuthority(new Role(jsonNode.get("role").toString().replace("\"","")));
            userRepo.save(userModel);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        System.out.println("USer jsonNode"+jsonNode);
    }
}
