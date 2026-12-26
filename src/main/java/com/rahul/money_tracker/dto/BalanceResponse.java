package com.rahul.money_tracker.dto;
import java.math.BigDecimal;
public record BalanceResponse(Long userId,BigDecimal balance,String currency) {}
