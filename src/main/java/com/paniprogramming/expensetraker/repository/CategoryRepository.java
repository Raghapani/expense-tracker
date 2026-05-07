package com.paniprogramming.expensetraker.repository;

import com.paniprogramming.expensetraker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {

}
