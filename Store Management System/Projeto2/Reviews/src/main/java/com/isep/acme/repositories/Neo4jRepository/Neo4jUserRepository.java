package com.isep.acme.repositories.Neo4jRepository;

import com.isep.acme.model.User;
import com.isep.acme.repositories.IRepos.IUserRepository;
import com.isep.acme.repositories.dataModels.Neo4j.Neo4jUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jTemplate;

import java.util.List;
import java.util.Optional;

public class Neo4jUserRepository implements IUserRepository {

    @Autowired
    private Neo4jTemplate neo4jTemplate;

    @Override
    public User save(User entity) {
        if(entity.getUsername() != null && entity.getPassword() != null && entity.getNif() != null && entity.getMorada()!= null)
        {
            String cypherQuery = "CREATE (n:Neo4jUser {fullName: '"+entity.getFullName()+"', morada: '"+entity.getMorada()+"', nif: '"+entity.getNif()+"', password: '"+entity.getPassword()+"', username:'"+entity.getUsername()+"' })";
            List<Neo4jUser> users = neo4jTemplate.findAll(cypherQuery, Neo4jUser.class);
            if(!users.isEmpty())
            {
                return users.get(0).toDomain();
            }
                return null;
        }
        return null;
    }

    @Override
    public Optional<User> findById(String userId) {
        String cypherQuery = "MATCH (n:Neo4jUser) WHERE ID(n) ="+userId+" RETURN n";
        List<Neo4jUser> users = neo4jTemplate.findAll(cypherQuery, Neo4jUser.class);
        System.out.println(users.get(0));
        if(!users.isEmpty())
        {
            return Optional.of(users.get(0).toDomain());
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        String cypherQuery = "MATCH (p:Neo4jUser {username:'"+username+"'}) return p";
        List<Neo4jUser> users = neo4jTemplate.findAll(cypherQuery, Neo4jUser.class);
        if(!users.isEmpty())
        {
            return Optional.of(users.get(0).toDomain());
        }
        return Optional.empty();
    }
}
