package com.rahul.money_tracker.dto;


import com.rahul.money_tracker.model.ExpenseCategory;

import lombok.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
  
public class UserAddExpenseDTO{
  @NotNull(message = "USER ID NOT FOUND")
  private Long userId;

  @NotNull(message = "AMOUNT REQUIRED")
    @DecimalMin(
        value = "0.01",
        message = "AMOUNT MUST BE GREATER THAN ZERO"
    )
  private BigDecimal amount;

  @NotNull(message = "Choose Your Category")
  private ExpenseCategory expense;
  @Size(max = 255)
  private String description;
  private LocalDateTime time;
}