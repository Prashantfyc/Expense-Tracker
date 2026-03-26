package com.expensetracker.repository;

import com.expensetracker.dto.ExpenseReportDto;
import com.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserId(Long userId);

    List<Expense> findByUserIdAndCategoryId(Long userId, Long categoryId);

    @Query("SELECT new com.expensetracker.dto.ExpenseReportDto(MONTH(e.date), YEAR(e.date), SUM(e.amount)) " +
           "FROM Expense e WHERE e.user.id = :userId " +
           "GROUP BY YEAR(e.date), MONTH(e.date) ORDER BY YEAR(e.date) DESC, MONTH(e.date) DESC")
    List<ExpenseReportDto> getMonthlyExpenseReport(@Param("userId") Long userId);
}
