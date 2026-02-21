package com.blackrock.autosave.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class QPeriod {
    private double fixed;
    private LocalDateTime start;
    private LocalDateTime end;
}
