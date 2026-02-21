package com.blackrock.autosave.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Expense {
    private LocalDateTime timestamp;
    private double amount;
}