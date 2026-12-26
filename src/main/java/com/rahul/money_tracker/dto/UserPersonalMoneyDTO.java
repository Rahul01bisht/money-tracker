package com.rahul.money_tracker.dto;


import com.rahul.money_tracker.model.TransferRecipient;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
  
public class UserPersonalMoneyDTO{
  @NotNull(message = "USER ID NOT FOUND")
  private Long userId;

  @NotNull(message = "AMOUNT REQUIRED")
    @DecimalMin(
        value = "0.01",
        message = "AMOUNT MUST BE GREATER THAN ZERO"
    )
  private BigDecimal amount;

  @NotNull(message = "Choose Your Category")
  private TransferRecipient recipient;
  @Size(max = 255)
  private String description;
}