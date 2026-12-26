package com.rahul.money_tracker.dto;
import com.rahul.money_tracker.model.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record TransactionRequest(
 @NotNull Long userId,
 @NotNull @DecimalMin(value="0.01") @Digits(integer=17,fraction=2) BigDecimal amount,
 IncomeCategory incomeCategory,
 ExpenseCategory expenseCategory,
 @Size(max=255) String description,
 LocalDateTime time
) {}
