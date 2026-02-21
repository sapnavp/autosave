package com.blackrock.autosave.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PPeriod {
    private double extra;
    private LocalDateTime start;
    private LocalDateTime end;
}