package com.blackrock.autosave.service;

import com.blackrock.autosave.model.KPeriod;
import com.blackrock.autosave.model.Transaction;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class KPeriodService {

    public List<KResult> calculateSavingsByKPeriods(
            List<Transaction> transactions,
            List<KPeriod> kPeriods) {

        List<KResult> results = new ArrayList<>();

        if (kPeriods == null || kPeriods.isEmpty()) {
            return results;
        }

        for (KPeriod k : kPeriods) {

            double sum = 0.0;

            for (Transaction t : transactions) {
                LocalDateTime txDate = DateUtils.parse(t.getDate());

                if (isWithinRange(txDate, k.getStart(), k.getEnd())) {
                    sum += t.getRemanent();
                }
            }

            results.add(new KResult(k.getStart(), k.getEnd(), sum));
        }

        return results;
    }

    private boolean isWithinRange(LocalDateTime timestamp,
                                  LocalDateTime start,
                                  LocalDateTime end) {

        return (timestamp.isEqual(start) || timestamp.isAfter(start)) &&
                (timestamp.isEqual(end) || timestamp.isBefore(end));
    }

    @Getter
    public static class KResult {
        private LocalDateTime start;
        private LocalDateTime end;
        private double amount;

        public KResult(LocalDateTime start, LocalDateTime end, double amount) {
            this.start = start;
            this.end = end;
            this.amount = amount;
        }

    }
}