package com.example.gis_integration.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static Long toTimestamp(String dateString) {
        LocalDate date = LocalDate.parse(dateString, DATE_FORMATTER);
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond();
    }

    public static String fromTimestamp(Long timestamp) {
        Instant instant = Instant.ofEpochSecond(timestamp);
        return instant.atZone(ZoneId.systemDefault()).toLocalDate().format(DATE_FORMATTER);
    }

    public static String getCurrentDate() {
        return LocalDate.now().format(DATE_FORMATTER);
    }
}