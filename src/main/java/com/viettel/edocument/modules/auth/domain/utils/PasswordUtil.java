package com.viettel.edocument.modules.auth.domain.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.viettel.edocument.modules.auth.domain.enums.PasswordScore;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Pattern;

public class PasswordUtil {

    public static String[] getBlackList() {
        try {
            String basePath = System.getProperty("user.dir");
            String path = basePath + "/App_Data/passwordblacklist.json";

            String json = new String(Files.readAllBytes(Paths.get(path)));

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, String[].class);

        } catch (Exception e) {
            throw new RuntimeException("Cannot read blacklist file", e);
        }
    }

    public static PasswordScore passwordStrength(String password) {
        String[] blacklist = getBlackList();

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is null or empty");
        }

        if (password.isEmpty())
            return PasswordScore.Blank;

        if (password.length() < 8)
            return PasswordScore.VeryWeak;

        // check blacklist
        for (String s : blacklist) {
            if (password.contains(s)) {
                return PasswordScore.Weak;
            }
        }

        String lowerCaseRegex = "(?=.*[a-z])";
        String upperCaseRegex = "(?=.*[A-Z])";
        String symbolsRegex = "(?=.*[!@#$%^&*])";
        String numericRegex = "(?=.*[0-9])";

        // Strong
        Pattern strongPattern = Pattern.compile(
                "^" + lowerCaseRegex + upperCaseRegex + numericRegex + symbolsRegex + "(?=.{8,})"
        );

        if (strongPattern.matcher(password).find()) {
            return PasswordScore.Strong;
        }

        // Medium
        Pattern mediumPattern = Pattern.compile(
                "^((" + lowerCaseRegex + upperCaseRegex + ")|" +
                        "(" + lowerCaseRegex + numericRegex + ")|" +
                        "(" + upperCaseRegex + numericRegex + ")|" +
                        "(" + upperCaseRegex + symbolsRegex + ")|" +
                        "(" + lowerCaseRegex + symbolsRegex + ")|" +
                        "(" + numericRegex + symbolsRegex + "))(?=.{6,})"
        );

        if (mediumPattern.matcher(password).find()) {
            return PasswordScore.Medium;
        }

        return PasswordScore.Weak;
    }
}
