package com.rahul.money_tracker.dto;


import com.rahul.money_tracker.model.TransferRecipient;

import lombok.*;


import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
  
public class UserGetSendMoneyDetailDTO{
  
  private TransferRecipient recipient;
  private BigDecimal amount;
  private BigDecimal balance;
  private String description;
  private LocalDateTime time;
  
}