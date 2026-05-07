package com.paniprogramming.expensetraker.controller;

import com.paniprogramming.expensetraker.dto.MonthlyExpenseDto;
import com.paniprogramming.expensetraker.model.ExpenseModel;
import com.paniprogramming.expensetraker.model.User;
import com.paniprogramming.expensetraker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import com.paniprogramming.expensetraker.model.Category;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    ExpenseService expenseService;

    @GetMapping("/getall")
    public List<ExpenseModel> getExpenses(){
        return expenseService.getExpenses();
    }

    @GetMapping("/{id}")
    public ExpenseModel getExpenseById(@PathVariable Long id){
        return expenseService.getExpenseById(id);
    }

    @PostMapping("/add")
    public void addExpense( @Valid @RequestBody ExpenseModel expense){

          expenseService.addExpense(expense);

    }

    @GetMapping("/category")
    public List<ExpenseModel>  getByCategory(@RequestParam(required = false)String category){
        if (category!=null){
            return expenseService. getByCategory(category);
        }
        return expenseService.getExpenses();
    }

    @GetMapping("/date")
    public List<ExpenseModel>  getByDate(@RequestParam(required = false)LocalDate date){
        if (date!=null){
            return expenseService. getByDate(date);
        }
        return expenseService.getExpenses();
    }


    @GetMapping("/between")
    public List<ExpenseModel> getExpenseBetween(@RequestParam LocalDate startdate,
                                                @RequestParam LocalDate enddate){
        if (startdate!=null && enddate!=null){
            return expenseService.getExpenseBetween(startdate,enddate);
        }
        return expenseService.getExpenses();
    }

    @GetMapping("/monthtotal")
    public double getMOnthTotalExpense(@RequestParam int year,@RequestParam int month){
       return expenseService.getMOnthTotalExpense(year,month);
    }

    @GetMapping("/monthexpenses")
    public List<ExpenseModel> getMonthlyExpenses(@RequestParam int year,@RequestParam int month){
        return expenseService.getMonthlyExpenses(year,month);
    }

    @GetMapping("/categoryexpense")
    public  List<MonthlyExpenseDto> getTotalByCategory(@RequestParam int year,@RequestParam int month){
        return expenseService.getTotalByCategory(year,month);
    }

    @GetMapping("/categorypercent")
    public List<MonthlyExpenseDto> getCategoryByPercentage(@RequestParam int year,@RequestParam int month){
        return expenseService.getCategoryByPercentage(year,month);
    }


    //yearwise what is spent
    @GetMapping("/yearexpense")
    public List<ExpenseModel> getExpenseByYear(@RequestParam int year){
        return expenseService.getExpenseByYear(year);
    }

    @GetMapping("/yeartotal")
    public double getTotalByYear(@RequestParam int year){
        return expenseService.getTotalByYear(year);
    }

    @GetMapping("/categoryyeartotal")
    public List<MonthlyExpenseDto> getTotalByCategoryByYear(@RequestParam int year){
        return  expenseService.getTotalByCategoryByYear(year);
    }

    @GetMapping("/percentageyeartotal")
    public List<MonthlyExpenseDto> getTotalByPercentageByYear(@RequestParam int year){
        return expenseService.getTotalByPercentageByYear(year);
    }

    @GetMapping("/highestcategorytotal")
    public MonthlyExpenseDto getHighestTotalByCategory(@RequestParam int year,int month){
        return expenseService.getHighestTotalByCategory(year,month);
    }

    @GetMapping
    public Page<ExpenseModel> getExpenseByPage(@RequestParam (required = false) String category,
                                               @RequestParam (required = false)LocalDate startdate,
                                               @RequestParam (required = false) LocalDate enddate,
                                               Pageable pageable){
        if (category!=null && startdate!=null && enddate!=null){
            return expenseService.getPageByCategoryAndDate(category,startdate,enddate,pageable);
        }
        return expenseService.getExpenseByPage(pageable);
    }

    @PostMapping("/category/add")
    public void addCategory(@RequestBody Category category){
        expenseService.addCategory(category);
    }

    @PostMapping("/adduser")
    public void addUser(@RequestBody User user){
        expenseService.addUser(user);
    }

}
