package com.blackrock.autosave.service;

import com.blackrock.autosave.model.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TemporalFilterService {

    public FilterResponse filter(
            List<Transaction> transactions,
            List<QPeriod> qPeriods,
            List<PPeriod> pPeriods,
            List<KPeriod> kPeriods
    ) {

        List<Transaction> valid = new ArrayList<>();
        List<InvalidTransaction> invalid = new ArrayList<>();

        for (Transaction tx : transactions) {

            try {

                applyQRules(tx, qPeriods);
                applyPRules(tx, pPeriods);

                if (!belongsToAnyKPeriod(tx, kPeriods)) {
                    invalid.add(buildInvalid(tx, "Transaction not inside any k period"));
                    continue;
                }

                valid.add(tx);

            } catch (Exception e) {
                invalid.add(buildInvalid(tx, e.getMessage()));
            }
        }

        return new FilterResponse(valid, invalid);
    }

    private void applyQRules(Transaction tx, List<QPeriod> qPeriods) {

        QPeriod bestMatch = null;

        for (QPeriod q : qPeriods) {
            if (isWithin(tx.getDate(), q.getStart(), q.getEnd())) {

                if (bestMatch == null ||
                        q.getStart().isAfter(bestMatch.getStart())) {
                    bestMatch = q;
                }
            }
        }

        if (bestMatch != null) {
            tx.setRemanent(bestMatch.getFixed());
        }
    }

    private void applyPRules(Transaction tx, List<PPeriod> pPeriods) {

        double extraSum = 0;

        for (PPeriod p : pPeriods) {
            if (isWithin(tx.getDate(), p.getStart(), p.getEnd())) {
                extraSum += p.getExtra();
            }
        }

        tx.setRemanent(tx.getRemanent() + extraSum);
    }

    private boolean belongsToAnyKPeriod(Transaction tx, List<KPeriod> kPeriods) {

        for (KPeriod k : kPeriods) {
            if (isWithin(tx.getDate(), k.getStart(), k.getEnd())) {
                return true;
            }
        }
        return false;
    }

    private boolean isWithin(LocalDateTime t,
                             LocalDateTime start,
                             LocalDateTime end) {
        return !t.isBefore(start) && !t.isAfter(end);
    }

    private InvalidTransaction buildInvalid(Transaction tx, String msg) {
        InvalidTransaction it = new InvalidTransaction();
        BeanUtils.copyProperties(tx, it);
        it.setMessage(msg);
        return it;
    }
}