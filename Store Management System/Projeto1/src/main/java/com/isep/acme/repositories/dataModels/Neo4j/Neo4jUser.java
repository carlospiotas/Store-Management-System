package com.isep.acme.repositories.dataModels.Neo4j;

import com.isep.acme.model.Role;
import com.isep.acme.model.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Getter
@Setter
@Node
public class Neo4jUser implements UserDetails {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue
    private Long userId;
    @Property(name = "username")
    private String username;

    @Property(name = "password")
    private String password;
    @Property(name = "fullName")
    private String fullName;

    //@ElementCollection
    @Property(name = "authorities")
    private Set<String> authorities = new HashSet<>();

    @Property(name = "nif")
    private String nif;

    @Property(name = "morada")
    private String morada;

    protected Neo4jUser() {}

    public Neo4jUser(final String username, final String password){
        this.username = username;
        this.password = password;
    }


    public Neo4jUser(final String username, final String password, final String fullName, final String nif, final String morada) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        setNif(nif);
        this.morada = morada;
    }

    public Neo4jUser(User user) {
        System.out.println(user.toString());
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.fullName = user.getFullName();
        setNif(user.getNif());
        this.morada = user.getMorada();
        this.userId = 1L;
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
        return null;
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public String getUsername() {
        return null;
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
        return false;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public User toDomain (){ //verificar long
        return new User(userId+"",username,password,fullName,nif,morada); //userId + ""
    }

    public Long getUserId() {
        return userId;
    }
    @Override
    public String toString() {
        return "Neo4jUser{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", fullName='" + fullName + '\'' +
                ", authorities=" + authorities +
                ", nif='" + nif + '\'' +
                ", morada='" + morada + '\'' +
                '}';
    }
}
