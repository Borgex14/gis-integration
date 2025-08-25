package com.example.gis_integration.util;

import java.util.regex.Pattern;

public class ValidationUtils {

    private static final Pattern INN_PATTERN = Pattern.compile("^\\d{10}|\\d{12}$");
    private static final Pattern TNVED_PATTERN = Pattern.compile("^\\d{10}$");
    private static final Pattern KI_PATTERN = Pattern.compile("^[0-9a-zA-Z]{44}$");
    private static final Pattern KITU_PATTERN = Pattern.compile("^[0-9a-zA-Z]{18}$");

    public static boolean isValidInn(String inn) {
        return inn != null && INN_PATTERN.matcher(inn).matches();
    }

    public static boolean isValidTnved(String tnved) {
        return tnved != null && TNVED_PATTERN.matcher(tnved).matches();
    }

    public static boolean isValidKi(String ki) {
        return ki != null && KI_PATTERN.matcher(ki).matches();
    }

    public static boolean isValidKitu(String kitu) {
        return kitu != null && KITU_PATTERN.matcher(kitu).matches();
    }

    public static boolean isValidProductionType(String productionType) {
        return "OWN_PRODUCTION".equals(productionType) || "CONTRACT_PRODUCTION".equals(productionType);
    }
}