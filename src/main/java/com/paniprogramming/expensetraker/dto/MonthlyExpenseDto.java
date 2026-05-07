package com.paniprogramming.expensetraker.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyExpenseDto {
    private String category;
    private double categorytotal;
    private double percentage;

    public MonthlyExpenseDto(String category, double categorytotal) {
        this.category = category;
        this.categorytotal = categorytotal;
    }
}
