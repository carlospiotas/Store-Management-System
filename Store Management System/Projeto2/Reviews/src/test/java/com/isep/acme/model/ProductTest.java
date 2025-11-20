package com.isep.acme.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {

    @Test
    void setSku() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        String expectedSku = "12563dcfvg41";
        product.setSku(expectedSku);
        assertEquals(expectedSku, product.getSku());
    }

    @Test
    void getDesignation() {
        String expectedDesignation = "glasses";
        Product product = new Product("12563dcfvg41", expectedDesignation, " stores glasses");
        assertEquals(expectedDesignation, product.getDesignation());
    }

    @Test
    void setDesignation() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        String expectedDesignation = "glasses";
        product.setDesignation(expectedDesignation);
        assertEquals(expectedDesignation, product.getDesignation());
    }

    @Test
    void getSku() {
        String expectedSku = "12563dcfvg41";
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        assertEquals(expectedSku, product.getSku());
    }

    @Test
    void updateProduct() {
        Product product = new Product("12563dcfvg41", "Glasses case", " stores glasses");
        Product product1 = new Product("12563dcfvg41", "glasses", " stores glasses");
        product.updateProduct(product1);

        assertEquals(product, product1);
    }
}
