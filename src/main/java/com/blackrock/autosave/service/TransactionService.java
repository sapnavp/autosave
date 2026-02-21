package com.blackrock.autosave.service;

import com.blackrock.autosave.model.Expense;
import com.blackrock.autosave.model.Transaction;

import java.util.List;

public class TransactionService {
    public List<Transaction> parse(List<Expense> expenses) {
        return expenses.stream()
                .map(e -> {
                    Transaction t = new Transaction();
                    t.setTimestamp(e.getTimestamp());
                    t.setAmount(e.getAmount());
                    double ceiling = Math.ceil(e.getAmount() / 100.0) * 100;
                    t.setCeiling(ceiling);
                    t.setRemanent(ceiling - e.getAmount());
                    return t;
                }).toList();
    }
}
