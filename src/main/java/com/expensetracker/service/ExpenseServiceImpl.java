package com.expensetracker.service;

import com.expensetracker.dto.ExpenseDto;
import com.expensetracker.dto.ExpenseReportDto;
import com.expensetracker.entity.Category;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.CategoryRepository;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private ExpenseRepository expenseRepository;
    private UserRepository userRepository;
    private CategoryRepository categoryRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository, 
                              UserRepository userRepository,
                              CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    private User getUserByUsername(String username) {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
    }

    private ExpenseDto mapToDto(Expense expense) {
        ExpenseDto dto = new ExpenseDto();
        dto.setId(expense.getId());
        dto.setAmount(expense.getAmount());
        dto.setDate(expense.getDate());
        dto.setDescription(expense.getDescription());
        dto.setCategoryId(expense.getCategory().getId());
        dto.setCategoryName(expense.getCategory().getName());
        return dto;
    }

    private Expense mapToEntity(ExpenseDto dto, User user, Category category) {
        Expense expense = new Expense();
        expense.setAmount(dto.getAmount());
        expense.setDescription(dto.getDescription());
        expense.setDate(dto.getDate());
        expense.setUser(user);
        expense.setCategory(category);
        return expense;
    }

    @Override
    public ExpenseDto addExpense(ExpenseDto expenseDto, String username) {
        User user = getUserByUsername(username);
        Category category = categoryRepository.findById(expenseDto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", expenseDto.getCategoryId()));

        Expense expense = mapToEntity(expenseDto, user, category);
        Expense savedExpense = expenseRepository.save(expense);

        return mapToDto(savedExpense);
    }

    @Override
    public ExpenseDto getExpense(Long expenseId, String username) {
        User user = getUserByUsername(username);
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", expenseId));
        
        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: Expense does not belong to you");
        }

        return mapToDto(expense);
    }

    @Override
    public List<ExpenseDto> getAllExpenses(String username) {
        User user = getUserByUsername(username);
        List<Expense> expenses = expenseRepository.findByUserId(user.getId());
        return expenses.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public List<ExpenseDto> getExpensesByCategory(Long categoryId, String username) {
        User user = getUserByUsername(username);
        List<Expense> expenses = expenseRepository.findByUserIdAndCategoryId(user.getId(), categoryId);
        return expenses.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public ExpenseDto updateExpense(ExpenseDto expenseDto, Long expenseId, String username) {
        User user = getUserByUsername(username);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", expenseId));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: Expense does not belong to you");
        }

        Category category = categoryRepository.findById(expenseDto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", expenseDto.getCategoryId()));

        expense.setAmount(expenseDto.getAmount());
        expense.setDescription(expenseDto.getDescription());
        expense.setDate(expenseDto.getDate());
        expense.setCategory(category);

        Expense updatedExpense = expenseRepository.save(expense);
        return mapToDto(updatedExpense);
    }

    @Override
    public void deleteExpense(Long expenseId, String username) {
        User user = getUserByUsername(username);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "id", expenseId));

        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: Expense does not belong to you");
        }

        expenseRepository.delete(expense);
    }

    @Override
    public List<ExpenseReportDto> getMonthlyReport(String username) {
        User user = getUserByUsername(username);
        return expenseRepository.getMonthlyExpenseReport(user.getId());
    }
}
