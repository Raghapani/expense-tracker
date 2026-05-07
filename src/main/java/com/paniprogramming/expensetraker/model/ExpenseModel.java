package com.paniprogramming.expensetraker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Positive(message = "amount must be positive value")
    private double amount;
    @NotBlank(message = "description is required")
    private String description;
    @NotNull(message = "date is required")
    private LocalDate date;
    @NotNull(message = "category is required")
    @ManyToOne
    private Category category;
    @ManyToOne
    private User user;
}
