package com.blackrock.autosave.model;

import lombok.Data;

import java.util.List;

@Data
public class ReturnRequest {

    private int age;
    private double wage;
    private double inflation;

    private List<QPeriod> q;
    private List<PPeriod> p;
    private List<KPeriod> k;

    private List<Transaction> transactions;
}