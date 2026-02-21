package com.blackrock.autosave.controller;

import com.blackrock.autosave.model.*;
import com.blackrock.autosave.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blackrock/challenge/v1")
public class ReturnController {

    private final TemporalRuleService temporalService = new TemporalRuleService();
    private final KPeriodService kService = new KPeriodService();
    private final ReturnService returnService = new ReturnService();

    @PostMapping("/returns:nps")
    public List<ReturnService.ReturnResult> calculateNPS(
            @RequestBody ReturnRequest request) {

        var processed =
                temporalService.applyTemporalRules(
                        request.getTransactions(),
                        request.getQ(),
                        request.getP());

        var kSavings =
                kService.calculateSavingsByKPeriods(
                        processed,
                        request.getK());

        return returnService.calculateNPS(
                kSavings,
                request.getAge(),
                request.getWage(),
                request.getInflation());
    }

    @PostMapping("/returns:index")
    public List<ReturnService.ReturnResult> calculateIndex(
            @RequestBody ReturnRequest request) {

        var processed =
                temporalService.applyTemporalRules(
                        request.getTransactions(),
                        request.getQ(),
                        request.getP());

        var kSavings =
                kService.calculateSavingsByKPeriods(
                        processed,
                        request.getK());

        return returnService.calculateIndex(
                kSavings,
                request.getAge(),
                request.getInflation());
    }
}