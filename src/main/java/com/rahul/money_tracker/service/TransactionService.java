package com.rahul.money_tracker.service;
import com.rahul.money_tracker.dto.TransactionRequest;
import com.rahul.money_tracker.exceptions.BadRequestException;
import com.rahul.money_tracker.model.*;
import com.rahul.money_tracker.repository.HistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class TransactionService {
 private final HistoryRepository history; private final UserService users; private final UserBalanceService balances;
 public TransactionService(HistoryRepository history,UserService users,UserBalanceService balances){this.history=history;this.users=users;this.balances=balances;}
 @Transactional
 public History addIncome(TransactionRequest request){
  if(request.incomeCategory()==null) throw new BadRequestException("incomeCategory is required");
  if(request.expenseCategory()!=null) throw new BadRequestException("Do not send expenseCategory for income");
  return save(request,TransactionType.INCOME);
 }
 @Transactional
 public History addExpense(TransactionRequest request){
  if(request.expenseCategory()==null) throw new BadRequestException("expenseCategory is required");
  if(request.incomeCategory()!=null) throw new BadRequestException("Do not send incomeCategory for expense");
  return save(request,TransactionType.EXPENSE);
 }
 private History save(TransactionRequest r,TransactionType type){
  users.requireActiveUser(r.userId());
  BigDecimal newBalance=balances.changeBalance(r.userId(),r.amount(),type==TransactionType.INCOME);
  History h=new History(); h.setUserId(r.userId()); h.setType(type); h.setAmount(r.amount());
  h.setIncomeCategory(r.incomeCategory()); h.setExpenseCategory(r.expenseCategory());
  h.setDescription(r.description()); h.setTime(r.time()==null?LocalDateTime.now():r.time()); h.setBalanceAfter(newBalance);
  return history.save(h);
 }
 @Transactional(readOnly=true)
 public List<History> getHistory(Long userId){users.requireActiveUser(userId);return history.findAllByUserIdOrderByTimeDescIdDesc(userId);}
}
