package com.blackrock.autosave.controller;

import com.blackrock.autosave.model.ParseRequest;
import com.blackrock.autosave.model.Transaction;
import com.blackrock.autosave.model.ValidatorRequest;
import com.blackrock.autosave.model.ValidatorResponse;
import com.blackrock.autosave.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/blackrock/challenge/v1")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // -------------------------
    // 1. transactions:parse
    // -------------------------
    @PostMapping("/transactions:parse")
    public List<Transaction> parse(@RequestBody ParseRequest request) {
        return transactionService.parse(request.getExpenses());
    }

    // -------------------------
    // 2. transactions:validator
    // -------------------------
    @PostMapping("/transactions:validator")
    public ValidatorResponse validate(@RequestBody ValidatorRequest request) {
        return transactionService.validate(
                request.getWage(),
                request.getTransactions()
        );
    }
}