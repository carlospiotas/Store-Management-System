package com.isep.acme.controller;



import com.isep.acme.controllers.ProductController;
import com.isep.acme.model.Product;
import com.isep.acme.model.ProductDTO;
import com.isep.acme.repositories.IRepos.IProductRepository;
import com.isep.acme.services.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
/*
@SpringBootTest
@AutoConfigureMockMvc*/
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
public class ProductControllerTest {

    @InjectMocks
    @Autowired
    ProductController productController;

    @InjectMocks
    @Autowired
    ProductServiceImpl productService;

    @Mock
    private IProductRepository productRepository;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }


    @Test
    void getProductBySku() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");

        when(productRepository.findBySku("12563dcfvg41")).thenReturn(java.util.Optional.of(product));

        ResponseEntity<ProductDTO> response = productController.getProductBySku("12563dcfvg41");
        ResponseEntity<ProductDTO> expected = ResponseEntity.ok().body(product.toDto());

        assertEquals(response,expected);
    }

    @Test
    void findAllByDesignation() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");

        List<Product> list =  new ArrayList<>();
        list.add(product);

        List<ProductDTO> listdto =  new ArrayList<>();
        listdto.add(product.toDto());

        when(productRepository.findByDesignation("Glasses case")).thenReturn(list);

        ResponseEntity<Iterable<ProductDTO>> result = productController.findAllByDesignation("Glasses case");
        ResponseEntity<Iterable<ProductDTO>> expected = ResponseEntity.ok().body(listdto);

        assertEquals(expected, result);
    }


    @Test
    void update() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        Product product1 = new Product("12563dcfvg41", "Glasses case", " stores");

        when(productRepository.findBySku("12563dcfvg41")).thenReturn(java.util.Optional.of(product));
        when(productRepository.updateBySku("12563dcfvg41",product)).thenReturn(product1);


        ResponseEntity<ProductDTO> result = productController.Update("12563dcfvg41", product1);
        ResponseEntity<ProductDTO> expected = ResponseEntity.ok().body(product1.toDto());


        assertEquals(expected, result);
    }
}
