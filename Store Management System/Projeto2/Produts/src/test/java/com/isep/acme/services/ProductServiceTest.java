package com.isep.acme.services;

import com.isep.acme.model.Product;
import com.isep.acme.model.ProductDTO;
import com.isep.acme.model.ProductDetailDTO;
import com.isep.acme.repositories.IRepos.IProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
public class ProductServiceTest {

    @InjectMocks
    ProductServiceImpl productService;

    @Mock
    private IProductRepository productRepository;


    @Test
    void findBySku() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");

        when(productRepository.findBySku("12563dcfvg41")).thenReturn(java.util.Optional.of(product));

        ProductDTO result = productService.findBySku("12563dcfvg41").get();

        assertEquals(product.toDto(), result);
    }

    @Test
    void findByDesignation() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");

        List<Product> list =  new ArrayList<>();
        list.add(product);

        List<ProductDTO> listdto =  new ArrayList<>();
        listdto.add(product.toDto());

        when(productRepository.findByDesignation("Glasses case")).thenReturn(list);

        Iterable<ProductDTO> result = productService.findByDesignation("Glasses case");

        assertEquals(listdto, result);
    }


    @Test
    void getDetails() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");

        when(productRepository.findBySku("12563dcfvg41")).thenReturn(java.util.Optional.of(product));

        ProductDetailDTO result = productService.getDetails("12563dcfvg41");

        ProductDetailDTO pddto = new ProductDetailDTO(product.getSku(),product.getDesignation(),product.getDescription());

        assertEquals(pddto, result);
    }


    @Test
    void updateBySku() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        Product product1 = new Product("12563dcfvg41", "Glasses", " stores glasses");

        when(productRepository.findBySku("asd578fgh333")).thenReturn(java.util.Optional.of(product));
        when(productRepository.updateBySku("asd578fgh333",product)).thenReturn(product1);


        ProductDTO result = productService.updateBySku("asd578fgh333", product1);


        assertEquals(product1.toDto(), result);
    }
}
