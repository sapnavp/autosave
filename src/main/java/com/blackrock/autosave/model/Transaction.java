package com.blackrock.autosave.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Transaction {
    private LocalDateTime timestamp;
    private double amount;
    private double ceiling;
    private double remanent;
}