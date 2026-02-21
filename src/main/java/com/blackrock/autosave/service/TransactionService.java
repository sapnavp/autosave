package com.blackrock.autosave.service;

import com.blackrock.autosave.model.Expense;
import com.blackrock.autosave.model.InvalidTransaction;
import com.blackrock.autosave.model.Transaction;
import com.blackrock.autosave.model.ValidatorResponse;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class TransactionService {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public List<Transaction> parse(List<Expense> expenses) {

        if (expenses == null) return Collections.emptyList();

        List<Transaction> result = new ArrayList<>();

        for (Expense expense : expenses) {

            double amount = expense.getAmount();

            double ceiling = Math.ceil(amount / 100.0) * 100;
            double remanent = ceiling - amount;

            Transaction transaction = new Transaction(
                    expense.getTimestamp(),
                    amount,
                    ceiling,
                    remanent
            );

            result.add(transaction);
        }

        return result;
    }

    public ValidatorResponse validate(double wage,
                                      List<Transaction> transactions) {

        List<Transaction> valid = new ArrayList<>();
        List<InvalidTransaction> invalid = new ArrayList<>();
        List<Transaction> duplicate = new ArrayList<>();

        Set<String> seen = new HashSet<>();

        for (Transaction t : transactions) {

            String key = t.getDate() + "-" + t.getAmount();

            // Duplicate check
            if (seen.contains(key)) {
                duplicate.add(t);
                continue;
            }

            seen.add(key);

            // Business rules
            if (t.getAmount() <= 0) {
                invalid.add(new InvalidTransaction(t, "Amount must be positive"));
                continue;
            }

            if (t.getAmount() > wage) {
                invalid.add(new InvalidTransaction(t, "Amount exceeds wage"));
                continue;
            }

            if (t.getCeiling() < t.getAmount()) {
                invalid.add(new InvalidTransaction(t, "Ceiling cannot be lower than amount"));
                continue;
            }

            valid.add(t);
        }

        return new ValidatorResponse(valid, invalid, duplicate);
    }
}