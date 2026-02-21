package com.blackrock.autosave.service;

import com.blackrock.autosave.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class TemporalRuleService {

    /**
     * Apply Q and P rules in correct order.
     * Step 1: Q override
     * Step 2: P additive
     */
    public List<Transaction> applyTemporalRules(
            List<Transaction> transactions,
            List<QPeriod> qPeriods,
            List<PPeriod> pPeriods) {

        if (transactions == null || transactions.isEmpty()) {
            return Collections.emptyList();
        }

        // Defensive copies
        List<Transaction> processed = new ArrayList<>(transactions);

        // -----------------------------
        // STEP 1 — APPLY Q RULES
        // -----------------------------

        // Sort Q periods:
        // 1. Latest start first (descending)
        // 2. If same start → preserve original order
        List<QPeriod> sortedQ = sortQPeriods(qPeriods);

        for (Transaction transaction : processed) {

            for (QPeriod q : sortedQ) {

                if (DateUtils.isWithinRange(
                        transaction.getTimestamp(),
                        q.getStart(),
                        q.getEnd())) {

                    // Override remanent
                    transaction.setRemanent(q.getFixed());
                    break; // Only one Q applies (highest priority)
                }
            }
        }

        // -----------------------------
        // STEP 2 — APPLY P RULES
        // -----------------------------

        if (pPeriods != null && !pPeriods.isEmpty()) {

            for (Transaction transaction : processed) {

                double extraTotal = 0.0;

                for (PPeriod p : pPeriods) {

                    if (DateUtils.isWithinRange(
                            transaction.getTimestamp(),
                            p.getStart(),
                            p.getEnd())) {

                        extraTotal += p.getExtra();
                    }
                }

                transaction.setRemanent(
                        transaction.getRemanent() + extraTotal
                );
            }
        }

        return processed;
    }

    /**
     * Q priority sorting logic:
     * - Latest start date first
     * - If same start date → first in original list wins
     */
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

    /**
     * Wrapper to preserve original index.
     */
    private static class QPeriodWrapper {
        QPeriod period;
        int index;

        QPeriodWrapper(QPeriod period, int index) {
            this.period = period;
            this.index = index;
        }
    }
}