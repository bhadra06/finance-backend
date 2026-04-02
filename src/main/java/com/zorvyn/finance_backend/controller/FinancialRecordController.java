package com.zorvyn.finance_backend.controller;

import com.zorvyn.finance_backend.model.FinancialRecord;
import com.zorvyn.finance_backend.model.RecordType;
import com.zorvyn.finance_backend.service.FinancialRecordService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService service;

    public FinancialRecordController(FinancialRecordService service) {
        this.service = service;
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public FinancialRecord create(@RequestBody FinancialRecord record) {
        return service.create(record);
    }


    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    // 🔓 ALL ROLES
    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public String getSummary() {
        Double income = service.getTotalIncome();
        Double expense = service.getTotalExpense();

        double net = (income != null ? income : 0) - (expense != null ? expense : 0);

        return "Income: " + income + ", Expense: " + expense + ", Net: " + net;
    }

    // 🔒 ADMIN ONLY
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public FinancialRecord update(@PathVariable Long id, @RequestBody FinancialRecord record) {
        return service.update(id, record);
    }

    // 🔒 ADMIN ONLY
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Record deleted successfully";
    }


    @GetMapping("/filter")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public List<FinancialRecord> filterByType(@RequestParam RecordType type) {
        return service.filterByType(type);
    }

    @GetMapping("/category-summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    public List<Object[]> categorySummary() {
        return service.getCategorySummary();
    }
}