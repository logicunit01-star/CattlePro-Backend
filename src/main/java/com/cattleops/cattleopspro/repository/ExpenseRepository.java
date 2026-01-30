package com.cattleops.cattleopspro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cattleops.cattleopspro.model.finance.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, String> {}
