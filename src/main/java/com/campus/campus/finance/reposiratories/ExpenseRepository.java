package com.campus.campus.finance.reposiratories;


import com.campus.campus.finance.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;    

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}