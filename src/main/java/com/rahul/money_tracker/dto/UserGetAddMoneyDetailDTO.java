package com.rahul.money_tracker.dto;


import com.rahul.money_tracker.model.IncomeCategory;

import lombok.*;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
  
public class UserGetAddMoneyDetailDTO{
  
  private IncomeCategory income;
  private BigDecimal amount;
  private BigDecimal balance;
  private String description;
  private LocalDateTime time;
  
}