package com.blackrock.autosave.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class Expense {

    private LocalDateTime timestamp; // "YYYY-MM-DD HH:mm:ss"
    private double amount;

}