package com.blackrock.autosave.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class ValidatorRequest {
    private double wage;
    private List<Transaction> transactions;

}
