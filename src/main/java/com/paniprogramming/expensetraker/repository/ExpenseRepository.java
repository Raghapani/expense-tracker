package com.paniprogramming.expensetraker.repository;

import com.paniprogramming.expensetraker.dto.MonthlyExpenseDto;
import com.paniprogramming.expensetraker.model.ExpenseModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseModel, Long> {

    List<ExpenseModel> findByCategory_Categoryname(String categoryname);

    List<ExpenseModel> findByDate(LocalDate date);

    List<ExpenseModel> findByDateBetween(LocalDate startdate, LocalDate enddate);

    @Query("select new com.paniprogramming.expensetraker.dto.MonthlyExpenseDto(e.category.categoryname,sum(e.amount)) "+
            "from ExpenseModel e where e.date between :start and :end group by e.category")
    List<MonthlyExpenseDto> getTotalByCategory(LocalDate start, LocalDate end);

    @Query("SELECT new com.paniprogramming.expensetraker.dto.MonthlyExpenseDto(e.category.categoryname, SUM(e.amount)) " +
            "FROM ExpenseModel e " +
            "WHERE e.date BETWEEN :start AND :end " +
            "GROUP BY e.category " +
            "ORDER BY SUM(e.amount) DESC")
    List<MonthlyExpenseDto> getHighestTotalByCategory(LocalDate start, LocalDate end);

    Page<ExpenseModel> findByCategoryIgnoreCaseAndDateBetween(String category,LocalDate startdate,
                                                              LocalDate enddate,Pageable pageable);
}
