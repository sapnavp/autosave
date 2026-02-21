package com.blackrock.autosave.service;

import com.blackrock.autosave.service.KPeriodService.KResult;

import java.util.ArrayList;
import java.util.List;

public class ReturnService {

    private static final double NPS_RATE = 0.0711;
    private static final double INDEX_RATE = 0.1449;

    public List<ReturnResult> calculateNPS(
            List<KResult> savings,
            int age,
            double monthlyWage,
            double inflation) {

        int years = age < 60 ? 60 - age : 5;
        double annualIncome = monthlyWage * 12;

        List<ReturnResult> results = new ArrayList<>();

        for (KResult k : savings) {

            double finalAmount =
                    k.getAmount() * Math.pow(1 + NPS_RATE, years);

            double realAmount =
                    finalAmount / Math.pow(1 + inflation, years);

            double deduction = Math.min(
                    k.getAmount(),
                    Math.min(annualIncome * 0.10, 200000)
            );

            double taxBenefit =
                    calculateTax(annualIncome)
                            - calculateTax(annualIncome - deduction);

            results.add(new ReturnResult(
                    k.getStart(),
                    k.getEnd(),
                    k.getAmount(),
                    realAmount,
                    taxBenefit
            ));
        }

        return results;
    }

    public List<ReturnResult> calculateIndex(
            List<KResult> savings,
            int age,
            double inflation) {

        int years = age < 60 ? 60 - age : 5;

        List<ReturnResult> results = new ArrayList<>();

        for (KResult k : savings) {

            double finalAmount =
                    k.getAmount() * Math.pow(1 + INDEX_RATE, years);

            double realAmount =
                    finalAmount / Math.pow(1 + inflation, years);

            results.add(new ReturnResult(
                    k.getStart(),
                    k.getEnd(),
                    k.getAmount(),
                    realAmount,
                    0
            ));
        }

        return results;
    }

    private double calculateTax(double income) {

        if (income <= 700000) return 0;

        if (income <= 1000000)
            return (income - 700000) * 0.10;

        if (income <= 1200000)
            return 30000 + (income - 1000000) * 0.15;

        if (income <= 1500000)
            return 60000 + (income - 1200000) * 0.20;

        return 120000 + (income - 1500000) * 0.30;
    }

    public static class ReturnResult {
        private Object start;
        private Object end;
        private double amount;
        private double profits;
        private double taxBenefit;

        public ReturnResult(Object start, Object end,
                            double amount,
                            double profits,
                            double taxBenefit) {
            this.start = start;
            this.end = end;
            this.amount = amount;
            this.profits = profits;
            this.taxBenefit = taxBenefit;
        }

        public Object getStart() { return start; }
        public Object getEnd() { return end; }
        public double getAmount() { return amount; }
        public double getProfits() { return profits; }
        public double getTaxBenefit() { return taxBenefit; }
    }
}