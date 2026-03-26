package com.expensetracker.controller;

import com.expensetracker.dto.ExpenseDto;
import com.expensetracker.dto.ExpenseReportDto;
import com.expensetracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@Tag(name = "Expenses", description = "Operations related to user expenses")
@SecurityRequirement(name = "Bearer Authentication")
public class ExpenseController {

    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @Operation(summary = "Add a new expense")
    @PostMapping
    public ResponseEntity<ExpenseDto> addExpense(@RequestBody ExpenseDto expenseDto, Principal principal) {
        ExpenseDto savedExpense = expenseService.addExpense(expenseDto, principal.getName());
        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @Operation(summary = "Get an expense by ID")
    @GetMapping("{id}")
    public ResponseEntity<ExpenseDto> getExpense(@PathVariable("id") Long expenseId, Principal principal) {
        ExpenseDto expenseDto = expenseService.getExpense(expenseId, principal.getName());
        return ResponseEntity.ok(expenseDto);
    }

    @Operation(summary = "Get all expenses of the logged-in user")
    @GetMapping
    public ResponseEntity<List<ExpenseDto>> getAllExpenses(Principal principal) {
        return ResponseEntity.ok(expenseService.getAllExpenses(principal.getName()));
    }

    @Operation(summary = "Filter expenses by category")
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ExpenseDto>> getExpensesByCategory(@PathVariable("categoryId") Long categoryId, Principal principal) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(categoryId, principal.getName()));
    }

    @Operation(summary = "Update an existing expense")
    @PutMapping("{id}")
    public ResponseEntity<ExpenseDto> updateExpense(@RequestBody ExpenseDto expenseDto, 
                                                    @PathVariable("id") Long expenseId,
                                                    Principal principal) {
        return ResponseEntity.ok(expenseService.updateExpense(expenseDto, expenseId, principal.getName()));
    }

    @Operation(summary = "Delete an expense")
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable("id") Long expenseId, Principal principal) {
        expenseService.deleteExpense(expenseId, principal.getName());
        return ResponseEntity.ok("Expense deleted successfully!");
    }

    @Operation(summary = "Get monthly expense summary report")
    @GetMapping("/report/monthly")
    public ResponseEntity<List<ExpenseReportDto>> getMonthlyReport(Principal principal) {
        return ResponseEntity.ok(expenseService.getMonthlyReport(principal.getName()));
    }
}
