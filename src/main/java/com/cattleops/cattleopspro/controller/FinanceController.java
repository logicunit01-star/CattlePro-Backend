package com.cattleops.cattleopspro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cattleops.cattleopspro.model.finance.*;
import com.cattleops.cattleopspro.service.FinanceService;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
@CrossOrigin(origins = "*")
public class FinanceController {

    @Autowired
    private FinanceService financeService;

    @GetMapping("/expenses")
    public List<Expense> getAllExpenses() {
        return financeService.getAllExpenses();
    }

    @PostMapping("/expenses")
    public Expense createExpense(@RequestBody Expense expense) {
        return financeService.saveExpense(expense);
    }

    @GetMapping("/sales")
    public List<Sale> getAllSales() {
        return financeService.getAllSales();
    }

    @PostMapping("/sales")
    public Sale createSale(@RequestBody Sale sale) {
        return financeService.saveSale(sale);
    }
    @DeleteMapping("/expenses/{id}")
    public void deleteExpense(@PathVariable String id) {
        financeService.deleteExpense(id);
    }

    @DeleteMapping("/sales/{id}")
    public void deleteSale(@PathVariable String id) {
        financeService.deleteSale(id);
    }
}
