package com.isep.acme.Unitário;

import com.isep.acme.model.IGeneratorSKU;
import com.isep.acme.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.parameters.P;

import java.lang.reflect.Constructor;

import static org.junit.jupiter.api.Assertions.*;

public class SkuGeneratorTest {

    @Value("${algorithm.sku}")
    private String skuAlgorithm;

    @Test
    void generateUniqueSku() throws Exception {
        Class<?> clazz = Class.forName("com.isep.acme.model.GeneratorSku1");

        // Obtém o construtor padrão da classe
        Constructor<?> constructor = clazz.getConstructor();

        // Instancia a classe
        IGeneratorSKU instance = (IGeneratorSKU) constructor.newInstance();


        Product product = new Product("sku","designation1","description1");
        Product product2 = new Product("sku","designation2","description2");

        String sku1 = instance.CreateSKU(product.getDesignation());
        String sku2 = instance.CreateSKU(product2.getDesignation());

        assertNotEquals(sku1, sku2);
    }

    @Test
    void generateSkuRightSizeGen1() throws Exception {
        Class<?> clazz = Class.forName("com.isep.acme.model.GeneratorSku1");

        Constructor<?> constructor = clazz.getConstructor();

        IGeneratorSKU instance = (IGeneratorSKU) constructor.newInstance();


        Product product = new Product("sku","designation1","description1");

        String sku = instance.CreateSKU(product.getDesignation());

        assertEquals(11, sku.length(), "Error, sku too small");
    }

    @Test
    void generateSkuRightSizeGen2() throws Exception {
        Class<?> clazz = Class.forName("com.isep.acme.model.GeneratorSku2");

        Constructor<?> constructor = clazz.getConstructor();

        IGeneratorSKU instance = (IGeneratorSKU) constructor.newInstance();


        Product product = new Product("sku","designation1","description1");

        String sku = instance.CreateSKU(product.getDesignation());

        assertEquals(10, sku.length(), "Error, sku too small");
    }
}
