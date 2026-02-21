package com.blackrock.autosave.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    public static boolean isWithinRange(LocalDateTime timestamp,
                                        LocalDateTime start,
                                        LocalDateTime end) {

        return (timestamp.isEqual(start) || timestamp.isAfter(start)) &&
                (timestamp.isEqual(end)   || timestamp.isBefore(end));
    }

//    private static final DateTimeFormatter FORMATTER =
//            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

//    public static LocalDateTime parse(String date) {
//        return LocalDateTime.parse(date, FORMATTER);
//    }

}
