package com.rahul.money_tracker.service;
import com.rahul.money_tracker.dto.BalanceResponse;
import com.rahul.money_tracker.exceptions.*;
import com.rahul.money_tracker.model.Balance;
import com.rahul.money_tracker.repository.BalanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
public class UserBalanceService {
 // Largest value that fits the balance column (precision 19, scale 2).
 private static final BigDecimal MAX_BALANCE=new BigDecimal("99999999999999999.99");
 private final BalanceRepository balances;
 public UserBalanceService(BalanceRepository balances){this.balances=balances;}
 @Transactional
 public void createOpeningBalance(Long userId){
  if(!balances.findByUserId(userId).isPresent()){
   Balance b=new Balance(); b.setUserId(userId); b.setBalance(BigDecimal.ZERO); balances.save(b);
  }
 }
 @Transactional(readOnly=true)
 public BalanceResponse getBalance(Long userId){
  Balance b=balances.findByUserId(userId).orElseThrow(()->new ResourceNotFoundException("Balance not found for user "+userId));
  return new BalanceResponse(userId,b.getBalance(),"INR");
 }
 @Transactional
 public BigDecimal changeBalance(Long userId,BigDecimal amount,boolean income){
  Balance b=balances.findByUserIdForUpdate(userId).orElseThrow(()->new ResourceNotFoundException("Balance not found for user "+userId));
  BigDecimal current=b.getBalance();
  if(income){
   BigDecimal total=current.add(amount);
   if(total.compareTo(MAX_BALANCE)>0) throw new BadRequestException("Balance limit exceeded");
   b.setBalance(total);
  }
  else {
   if(current.compareTo(amount)<0) throw new BadRequestException("Insufficient balance");
   b.setBalance(current.subtract(amount));
  }
  return b.getBalance();
 }
}
