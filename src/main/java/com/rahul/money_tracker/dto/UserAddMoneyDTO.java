package com.rahul.money_tracker.dto;


import com.rahul.money_tracker.model.IncomeCategory;

import lombok.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
  
  
public class UserAddMoneyDTO{
  @NotNull(message = "USER ID NOT FOUND")
  private Long userId;

  @NotNull(message = "AMOUNT REQUIRED")
    @DecimalMin(
        value = "0.01",
        message = "AMOUNT MUST BE GREATER THAN ZERO"
    )
  private BigDecimal amount;

  @NotNull(message = "Choose Your Category")
  private IncomeCategory income;
  @Size(max = 255)
  private String description;
  private LocalDateTime time;
}