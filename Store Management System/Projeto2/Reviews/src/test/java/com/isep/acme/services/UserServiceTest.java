package com.isep.acme.services;

import com.isep.acme.model.Product;
import com.isep.acme.model.ProductDTO;
import com.isep.acme.model.User;
import com.isep.acme.model.UserView;
import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.repositories.IRepos.IUserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
public class UserServiceTest {

    @InjectMocks
    UserService userService;

    @Mock
    private IUserRepository userRepository;


    @Test
    void getUserId() {
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");

        when(userRepository.findById("2123123")).thenReturn(java.util.Optional.of(admin1));

        User result = userService.getUserId("2123123").get();

        assertEquals(admin1, result);
    }
    @Test
    void getUserByUsername() {
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");

        when(userRepository.findByUsername("admin1@mail.com")).thenReturn(java.util.Optional.of(admin1));

        User result = userService.getUserByUsername("admin1@mail.com").get();

        assertEquals(admin1, result);

    }
    @Test
    void loadUserByUsername() {
        User admin1 = new User("admin1@mail.com", "AdminPW1",
                "Jose Antonio", "355489123", "Rua Um");

        when(userRepository.findByUsername("admin1@mail.com")).thenReturn(java.util.Optional.of(admin1));

        UserDetails result = userService.loadUserByUsername("admin1@mail.com");

        assertEquals(admin1, result);
    }


}
