package com.viettel.edocument.modules.auth.domain.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Random;

public class GeneratorPassword {

    public static final int SALT_SIZE = 16;

    public static String encodePassword(String pass, String salt) {
        try {
            String input = pass + salt;
            byte[] bIn = input.getBytes(StandardCharsets.UTF_16LE); // Unicode = UTF-16LE trong C#

            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            byte[] bRet = sha.digest(bIn);

            return Base64.getEncoder().encodeToString(bRet);
        } catch (Exception e) {
            throw new RuntimeException("Error encoding password", e);
        }
    }

    public static String generateSalt() {
        StringBuilder strBuild = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < SALT_SIZE; i++) {
            double flt = random.nextDouble();
            int shift = (int) Math.floor(25 * flt);
            char letter = (char) (shift + 65);
            strBuild.append(letter);
        }
        return strBuild.toString().toUpperCase();
    }
}
