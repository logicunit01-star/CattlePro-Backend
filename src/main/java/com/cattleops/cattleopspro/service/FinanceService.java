package com.cattleops.cattleopspro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.cattleops.cattleopspro.model.finance.*;
import com.cattleops.cattleopspro.repository.*;
import java.util.List;

@Service
public class FinanceService {

    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private SaleRepository saleRepository;

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Sale saveSale(Sale sale) {
        return saleRepository.save(sale);
    }
    public void deleteExpense(String id) {
        expenseRepository.deleteById(id);
    }

    public void deleteSale(String id) {
        saleRepository.deleteById(id);
    }
}
