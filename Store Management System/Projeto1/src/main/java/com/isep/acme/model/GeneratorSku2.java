package com.isep.acme.model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class GeneratorSku2 implements  IGeneratorSKU
{
    /**
     * method to generate a sku, by converting the designation of the product from decimal form to hexadecimal, retrieving
     * the 10 middle characters
     * @param designation
     * @return
     */

    @Override
    public String CreateSKU(String designation)
    {
        try
        {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(designation.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = String.format("%02x", b);
                sb.append(hex);
            }
            String hexHashCode = sb.toString();
            int length = hexHashCode.length();
            int startIndex = (length -10 ) >> 1;
            int endIndex = startIndex + 10;

            return hexHashCode.substring(startIndex,endIndex);
        } catch (NoSuchAlgorithmException e)
        {
            e.printStackTrace();
            return "";
        }
    }
}

