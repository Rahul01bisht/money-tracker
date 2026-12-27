
package com.rahul.money_tracker.service;

import com.rahul.money_tracker.dto.*;
import com.rahul.money_tracker.exceptions.ResourceNotFoundException;
import com.rahul.money_tracker.model.History;
import com.rahul.money_tracker.repository.HistoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserHistory {

    @Autowired
    HistoryRepository repo;

    @Autowired
    UserBalanceService balanceService;

    @Autowired
    UserService userService;

    // ADD MONEY
    public MessageResponseDTO addMoney(UserAddMoneyDTO dto) {

        if (!userService.isUserExist(dto.getUserId())) {
            throw new ResourceNotFoundException("User Not Found");
        }

        History history = new History();

        history.setUserId(dto.getUserId());
        history.setAmount(dto.getAmount());
        history.setIncome(dto.getIncome());
        history.setDescription(dto.getDescription());

        if (dto.getTime() != null) {
            history.setTime(dto.getTime());
        }

        history.setBalance(
            balanceService.add(dto.getUserId(), dto.getAmount())
        );

        repo.save(history);

        return new MessageResponseDTO(
            "Successful",
            LocalDateTime.now()
        );
    }

    // ADD EXPENSE
    public MessageResponseDTO addExpence(UserAddExpenseDTO dto) {

        if (!userService.isUserExist(dto.getUserId())) {
            throw new ResourceNotFoundException("User Not Found");
        }

        History history = new History();

        history.setUserId(dto.getUserId());
        history.setAmount(dto.getAmount());
        history.setExpense(dto.getExpense());
        history.setDescription(dto.getDescription());

        if (dto.getTime() != null) {
            history.setTime(dto.getTime());
        }

        history.setBalance(
            balanceService.subtract(dto.getUserId(), dto.getAmount())
        );

        repo.save(history);

        return new MessageResponseDTO(
            "Successful",
            LocalDateTime.now()
        );
    }
}
