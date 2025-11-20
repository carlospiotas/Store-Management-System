package com.isep.acme.model;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {

    @Test
    void addAuthority() {
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");
        admin1.addAuthority(new Role(Role.Admin));
        Set<Role> roles1 = new HashSet<>();
        roles1.add(new Role(Role.Admin));
        Set<Role> roles2 = admin1.getAuthorities();

        assertEquals(roles1, roles2);
    }

    @Test
    void setNif() {
        String newnif = "446789054";
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");
        admin1.setNif(newnif);

        assertEquals(newnif, admin1.getNif());
    }

    @Test
    void getUsername() {
        String username = "admin1@mail.com";
        User admin1 = new User(username, "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");

        assertEquals(username, admin1.getUsername());
    }

    @Test
    void getNif() {
        String nif = "355489123";
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", nif, "Rua Um");

        assertEquals(nif, admin1.getNif());
    }

    @Test
    void getMorada() {
        String morada = "Rua Um";
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", morada);

        assertEquals(morada, admin1.getMorada());
    }

    @Test
    void setUsername() {
        String newusername = "admin2@mail.com";
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");
        admin1.setUsername(newusername);

        assertEquals(newusername, admin1.getUsername());
    }

    @Test
    void setMorada() {
        String newMorada = "Rua Dois";
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");
        admin1.setMorada(newMorada);

        assertEquals(newMorada, admin1.getMorada());
    }
}
