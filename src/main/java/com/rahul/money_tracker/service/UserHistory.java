package com.rahul.money_tracker.service;

import com.rahul.money_tracker.dto.MessageResponseDTO;
import com.rahul.money_tracker.dto.TransactionRequest;
import com.rahul.money_tracker.dto.UserAddExpenseDTO;
import com.rahul.money_tracker.dto.UserAddMoneyDTO;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserHistory {

    private final TransactionService transactionService;

    public UserHistory(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // ADD MONEY
    public MessageResponseDTO addMoney(UserAddMoneyDTO dto) {
        transactionService.addIncome(new TransactionRequest(
            dto.getUserId(),
            dto.getAmount(),
            dto.getIncome(),
            null,
            dto.getDescription(),
            dto.getTime()
        ));
        return new MessageResponseDTO("Successful", LocalDateTime.now());
    }

    // ADD EXPENSE
    public MessageResponseDTO addExpence(UserAddExpenseDTO dto) {
        transactionService.addExpense(new TransactionRequest(
            dto.getUserId(),
            dto.getAmount(),
            null,
            dto.getExpense(),
            dto.getDescription(),
            dto.getTime()
        ));
        return new MessageResponseDTO("Successful", LocalDateTime.now());
    }
}
