package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDto;
import com.expensetracker.dto.ExpenseReportDto;

import java.util.List;

public interface ExpenseService {
    ExpenseDto addExpense(ExpenseDto expenseDto, String username);
    ExpenseDto getExpense(Long expenseId, String username);
    List<ExpenseDto> getAllExpenses(String username);
    List<ExpenseDto> getExpensesByCategory(Long categoryId, String username);
    ExpenseDto updateExpense(ExpenseDto expenseDto, Long expenseId, String username);
    void deleteExpense(Long expenseId, String username);
    List<ExpenseReportDto> getMonthlyReport(String username);
}
