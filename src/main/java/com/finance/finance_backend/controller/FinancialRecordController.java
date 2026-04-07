package com.finance.finance_backend.controller;

import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.service.FinancialRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {

    private final FinancialRecordService service;

    // constructor
    public FinancialRecordController(FinancialRecordService service) {
        this.service = service;
    }

    // create new record
    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record) {
        return service.create(record);
    }

    // get all records
    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    // dashboard summary
    @GetMapping("/dashboard")
    public Map<String, Double> dashboard() {
        return service.getSummary();
    }
}