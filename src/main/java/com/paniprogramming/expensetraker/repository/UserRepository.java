package com.paniprogramming.expensetraker.repository;

import com.paniprogramming.expensetraker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
