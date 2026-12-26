package com.rahul.money_tracker.controller;
import com.rahul.money_tracker.dto.*;
import com.rahul.money_tracker.model.History;
import com.rahul.money_tracker.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api")
public class MoneyController {
 private final TransactionService transactions; private final UserBalanceService balances;
 public MoneyController(TransactionService transactions,UserBalanceService balances){this.transactions=transactions;this.balances=balances;}
 @PostMapping("/income") public ResponseEntity<History> income(@Valid @RequestBody TransactionRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(transactions.addIncome(r));}
 @PostMapping("/expenses") public ResponseEntity<History> expense(@Valid @RequestBody TransactionRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(transactions.addExpense(r));}
 @GetMapping("/users/{userId}/balance") public BalanceResponse balance(@PathVariable Long userId){return balances.getBalance(userId);}
 @GetMapping("/users/{userId}/transactions") public List<History> history(@PathVariable Long userId){return transactions.getHistory(userId);}
}
