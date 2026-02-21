package com.blackrock.autosave.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class KPeriod {
    private LocalDateTime start;
    private LocalDateTime end;
}
