package com.paniprogramming.expensetraker.service;

import com.paniprogramming.expensetraker.dto.MonthlyExpenseDto;
import com.paniprogramming.expensetraker.model.ExpenseModel;
import com.paniprogramming.expensetraker.model.User;
import com.paniprogramming.expensetraker.repository.CategoryRepository;
import com.paniprogramming.expensetraker.repository.ExpenseRepository;
import com.paniprogramming.expensetraker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.paniprogramming.expensetraker.model.Category;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    ExpenseRepository expenseRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    UserRepository userRepository;

    public void addExpense(ExpenseModel expense) {
        Long userid=expense.getUser().getId();
        User user= userRepository.findById(userid).orElseThrow(()->new RuntimeException("user not found"));
        expense.setUser(user);
        expenseRepository.save(expense);
    }

    public List<ExpenseModel> getExpenses() {
         return expenseRepository.findAll();
    }

    public List<ExpenseModel> getByCategory(String category) {
        return expenseRepository.findByCategory_Categoryname(category);
    }

    public List<ExpenseModel> getByDate(LocalDate date) {
        return expenseRepository.findByDate(date);
    }

    public ExpenseModel getExpenseById(Long id) {
        return expenseRepository.findById(id).get();
    }

    public List<ExpenseModel> getExpenseBetween(LocalDate startdate, LocalDate enddate) {
        return expenseRepository.findByDateBetween(startdate,enddate);
    }

    public double getMOnthTotalExpense(int year, int month) {
       LocalDate start=LocalDate.of(year,month,1);
       LocalDate end=start.withDayOfMonth(start.lengthOfMonth());
       List<ExpenseModel> expenses= expenseRepository.findByDateBetween(start,end);
       double total= expenses.stream().mapToDouble(ExpenseModel::getAmount).sum();
       return total;
    }

    public List<ExpenseModel> getMonthlyExpenses(int year, int month) {
        LocalDate start=LocalDate.of(year,month,1);
        LocalDate end=start.withDayOfMonth(start.lengthOfMonth());
        return expenseRepository.findByDateBetween(start,end);
    }

    public  List<MonthlyExpenseDto> getTotalByCategory(int year, int month) {
        LocalDate start=LocalDate.of(year,month,1);
        LocalDate end=start.withDayOfMonth(start.lengthOfMonth());
        return expenseRepository.getTotalByCategory(start,end);
    }

    public List<MonthlyExpenseDto> getCategoryByPercentage(int year, int month) {
        LocalDate start=LocalDate.of(year,month,1);
        LocalDate end=start.withDayOfMonth(start.lengthOfMonth());
        List<MonthlyExpenseDto> expense= expenseRepository.getTotalByCategory(start,end);
        double overalltotal=expense.stream().mapToDouble(MonthlyExpenseDto::getCategorytotal).sum();
        for (MonthlyExpenseDto dto :expense){
            double percentage=(dto.getCategorytotal()/overalltotal)*100;
            dto.setPercentage(percentage);
        }
        return expense;
    }

    public List<ExpenseModel> getExpenseByYear(int year) {
        LocalDate start=LocalDate.of(year,1,1);
        LocalDate end=start.withDayOfYear(start.lengthOfYear());
        return expenseRepository.findByDateBetween(start,end);

    }

    public double getTotalByYear(int year) {
        LocalDate start=LocalDate.of(year,1,1);
        LocalDate end=start.withDayOfYear(start.lengthOfYear());
        List<ExpenseModel> list= expenseRepository.findByDateBetween(start,end);
        return list.stream().mapToDouble(ExpenseModel::getAmount).sum();

    }

    public List<MonthlyExpenseDto> getTotalByCategoryByYear(int year) {
        LocalDate start=LocalDate.of(year,1,1);
        LocalDate end=start.withDayOfYear(start.lengthOfYear());
        return expenseRepository.getTotalByCategory(start,end);
    }

    public List<MonthlyExpenseDto> getTotalByPercentageByYear(int year) {
        LocalDate start=LocalDate.of(year,1,1);
        LocalDate end=start.withDayOfYear(start.lengthOfYear());
        List<MonthlyExpenseDto> list= expenseRepository.getTotalByCategory(start,end);
        double overall=list.stream().mapToDouble(MonthlyExpenseDto::getCategorytotal).sum();
        for (MonthlyExpenseDto dto:list){
            double percentage=(dto.getCategorytotal()/overall)*100;
            dto.setPercentage(percentage);
        }
        return list;
    }

    public MonthlyExpenseDto getHighestTotalByCategory(int year, int month) {
        LocalDate start=LocalDate.of(year,month,1);
        LocalDate end=start.withDayOfMonth(start.lengthOfMonth());
        List<MonthlyExpenseDto> list= expenseRepository.getHighestTotalByCategory(start,end);
        return list.isEmpty()?null:list.get(0);
    }

    public Page<ExpenseModel> getExpenseByPage(Pageable pageable) {
        return expenseRepository.findAll(pageable);
    }

    public Page<ExpenseModel> getPageByCategoryAndDate(String category,LocalDate startdate,
                                                       LocalDate enddate,Pageable pageable) {
        return expenseRepository.findByCategoryIgnoreCaseAndDateBetween(category,startdate,enddate, pageable);
    }


    public void addCategory(Category category) {
       categoryRepository.save(category);
    }

    public void addUser(User user) {
        userRepository.save(user);
    }
}
