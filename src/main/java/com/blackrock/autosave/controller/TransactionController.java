package com.blackrock.autosave.controller;

import com.blackrock.autosave.model.*;
import com.blackrock.autosave.service.TemporalFilterService;
import com.blackrock.autosave.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/blackrock/challenge/v1")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;
    @Autowired
    private TemporalFilterService service;

//    public TransactionController(TransactionService transactionService) {
//        this.transactionService = transactionService;
//    }
//    public TransactionController(TemporalFilterService service) {
//        this.service = service;
//    }


    @PostMapping("/transactions:parse")
    public List<Transaction> parse(@RequestBody ParseRequest request) {
        return transactionService.parse(request.getExpenses());
    }

    @PostMapping("/transactions:validator")
    public ValidatorResponse validate(@RequestBody ValidatorRequest request) {
        return transactionService.validate(
                request.getWage(),
                request.getTransactions()
        );
    }
    @PostMapping("/transactions:filter")
    public ResponseEntity<FilterResponse> filter(
            @RequestBody FilterRequest request) {

        FilterResponse response = service.filter(
                request.getTransactions(),
                request.getQ(),
                request.getP(),
                request.getK()
        );

        return ResponseEntity.ok(response);
    }
}