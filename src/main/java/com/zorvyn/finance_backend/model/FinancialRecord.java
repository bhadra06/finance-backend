package com.zorvyn.finance_backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import com.zorvyn.finance_backend.model.RecordType;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private RecordType type;

    private String category;
    private LocalDate date;
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;
}