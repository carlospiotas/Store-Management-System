package com.isep.acme.repositories.dataModels.mongo;

import com.isep.acme.model.Role;
import com.isep.acme.model.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.userdetails.UserDetails;

import javax.persistence.ElementCollection;
import javax.persistence.GeneratedValue;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import java.lang.annotation.Documented;
import java.util.*;


@Getter
@Setter
@Document
public class MongoUser implements UserDetails  {

    private static final long serialVersionUID = 1L;

    @Id
    private String userId;


    @Email
    @Indexed(unique = true)
    @NotNull
    private String username;

    private String password;

    private String fullName;

    @ElementCollection
    private Set<String> authorities = new HashSet<>();

    @Indexed(unique = true)
    @NotNull
    private String nif;

    @NotNull
    private String morada;


    protected MongoUser() {}

    public MongoUser(final String username, final String password){
        this.username = username;
        this.password = password;
    }


    public MongoUser(final String username, final String password, final String fullName, final String nif, final String morada) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        setNif(nif);
        this.morada = morada;
    }

    public MongoUser(User user) {
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.fullName = user.getFullName();
        setNif(user.getNif());
        this.morada = user.getMorada();
    }

    public void addAuthority(Role r) {
        authorities.add(r.getAuthority());
    }

    public void setNif(String nif) {
        if(nif.length() != 9) {
            throw new IllegalArgumentException("NIF must be 9 characters.");
        }
        this.nif = nif;
    }

    @Override
    public Collection<Role> getAuthorities(){
        List<Role> roles = new ArrayList<>();
        for(String auth: authorities){
            roles.add(new Role(auth));
        }
        return roles;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public User toDomain (){
        return new User(username,password,fullName,nif,morada);

    }

    @Override
    public String toString() {
        return "MongoUser{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", fullName='" + fullName + '\'' +
                ", authorities=" + authorities +
                ", nif='" + nif + '\'' +
                ", morada='" + morada + '\'' +
                '}';
    }
}
