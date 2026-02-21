package com.blackrock.autosave.service;

import java.time.LocalDateTime;

public class DateUtils {
    public static boolean isWithinRange(LocalDateTime timestamp,
                                        LocalDateTime start,
                                        LocalDateTime end) {

        return (timestamp.isEqual(start) || timestamp.isAfter(start)) &&
                (timestamp.isEqual(end)   || timestamp.isBefore(end));
    }
}
