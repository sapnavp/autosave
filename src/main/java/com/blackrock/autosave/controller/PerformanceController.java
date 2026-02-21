package com.blackrock.autosave.controller;

import com.blackrock.autosave.model.PerformanceResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blackrock/challenge/v1")
public class PerformanceController {

    @GetMapping("/performance")
    public PerformanceResponse performance() {

        Runtime runtime = Runtime.getRuntime();

        long memory =
                (runtime.totalMemory() - runtime.freeMemory())
                        / (1024 * 1024);

        int threads = Thread.activeCount();

        return new PerformanceResponse(
                memory + " MB",
                threads
        );
    }
}