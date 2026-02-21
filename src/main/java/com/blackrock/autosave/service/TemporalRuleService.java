package com.blackrock.autosave.service;

import com.blackrock.autosave.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class TemporalRuleService {

    public List<Transaction> applyTemporalRules(
            List<Transaction> transactions,
            List<QPeriod> qPeriods,
            List<PPeriod> pPeriods) {

        if (transactions == null || transactions.isEmpty()) {
            return Collections.emptyList();
        }

        List<Transaction> processed = new ArrayList<>(transactions);

        List<QPeriod> sortedQ = sortQPeriods(qPeriods);

        for (Transaction transaction : processed) {

            LocalDateTime txDate =
                    DateUtils.parse(transaction.getDate());

            for (QPeriod q : sortedQ) {

                if (DateUtils.isWithinRange(
                        txDate,
                        q.getStart(),
                        q.getEnd())) {

                    transaction.setRemanent(q.getFixed());
                    break;
                }
            }

            double extraTotal = 0.0;

            for (PPeriod p : pPeriods) {

                if (DateUtils.isWithinRange(
                        txDate,
                        p.getStart(),
                        p.getEnd())) {

                    extraTotal += p.getExtra();
                }
            }

            transaction.setRemanent(
                    transaction.getRemanent() + extraTotal
            );
        }
        return processed;
    }

    private List<QPeriod> sortQPeriods(List<QPeriod> qPeriods) {

        if (qPeriods == null || qPeriods.isEmpty()) {
            return Collections.emptyList();
        }

        // Attach original index to preserve order for ties
        List<QPeriodWrapper> wrapped = new ArrayList<>();

        for (int i = 0; i < qPeriods.size(); i++) {
            wrapped.add(new QPeriodWrapper(qPeriods.get(i), i));
        }

        wrapped.sort((a, b) -> {
            int compareStart =
                    b.period.getStart().compareTo(a.period.getStart());

            if (compareStart != 0) {
                return compareStart;
            }

            // Same start → original index ascending
            return Integer.compare(a.index, b.index);
        });

        return wrapped.stream()
                .map(w -> w.period)
                .collect(Collectors.toList());
    }

    private static class QPeriodWrapper {
        QPeriod period;
        int index;

        QPeriodWrapper(QPeriod period, int index) {
            this.period = period;
            this.index = index;
        }
    }
}