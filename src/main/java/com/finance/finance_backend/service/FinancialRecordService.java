package com.finance.finance_backend.service;

import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.model.RecordType;
import com.finance.finance_backend.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository repository;

    // constructor
    public FinancialRecordService(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    // create record
    public FinancialRecord create(FinancialRecord record) {
        return repository.save(record);
    }

    // get all records
    public List<FinancialRecord> getAll() {
        return repository.findAll();
    }

    // dashboard summary
    public Map<String, Double> getSummary() {

        List<FinancialRecord> records = repository.findAll();

        double income = records.stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        double expense = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", income);
        summary.put("totalExpense", expense);
        summary.put("netBalance", income - expense);

        return summary;
    }
}