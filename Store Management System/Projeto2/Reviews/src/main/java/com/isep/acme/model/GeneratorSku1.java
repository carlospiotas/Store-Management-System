package com.isep.acme.model;

import java.util.Random;

public class GeneratorSku1 implements IGeneratorSKU {

    /**
     * method to generate a sku with the following format
     * Alg/ letter /alg/ letter /alg/ let / Letter / alg / letter / alg / special caracter
     * @param designation
     * @return
     */
    @Override
    public String CreateSKU(String designation) {

        StringBuilder sb = new StringBuilder();
        String specialCharacters = "!@#$%^&*()_-+=<>?";
        Random random  = new Random();

        // 3 pattern algarism / letter
        for (int i = 0 ; i<=2 ; i++){
            sb.append(random.nextInt((9) + 1));
            sb.append((char) (97 + random.nextInt(25)));
        }
        // 2 pattern letter / algarism
        for (int i = 0 ; i<=1 ; i++){
            sb.append((char) (97 + random.nextInt(25)));
            sb.append(random.nextInt((9) + 1));
        }
        // generate random special character
        sb.append(specialCharacters.charAt(random.nextInt(specialCharacters.length())));
        return sb.toString();
    }
}
