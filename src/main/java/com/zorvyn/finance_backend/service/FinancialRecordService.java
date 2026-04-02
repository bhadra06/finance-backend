package com.zorvyn.finance_backend.service;

import com.zorvyn.finance_backend.model.FinancialRecord;
import com.zorvyn.finance_backend.model.RecordType;
import com.zorvyn.finance_backend.model.User;
import com.zorvyn.finance_backend.repository.FinancialRecordRepository;
import com.zorvyn.finance_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository repo;
    private final UserRepository userRepository;

    public FinancialRecordService(FinancialRecordRepository repo, UserRepository userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    // 🔥 FIXED CREATE METHOD
    public FinancialRecord create(FinancialRecord record) {

        if (record.getCreatedBy() == null || record.getCreatedBy().getId() == null) {
            throw new RuntimeException("User ID is required");
        }

        Long userId = record.getCreatedBy().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        record.setCreatedBy(user);

        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public FinancialRecord update(Long id, FinancialRecord newRecord) {
        FinancialRecord existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        existing.setAmount(newRecord.getAmount());
        existing.setType(newRecord.getType());
        existing.setCategory(newRecord.getCategory());
        existing.setDate(newRecord.getDate());
        existing.setDescription(newRecord.getDescription());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<FinancialRecord> filterByType(RecordType type) {
        return repo.findByType(type);
    }

    public Double getTotalIncome() {
        return repo.findByType(RecordType.INCOME)
                .stream()
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public Double getTotalExpense() {
        return repo.findByType(RecordType.EXPENSE)
                .stream()
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public List<Object[]> getCategorySummary() {
        return repo.getCategorySummary();
    }
}