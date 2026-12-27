package com.rahul.money_tracker.service;
import com.rahul.money_tracker.dto.*;
import com.rahul.money_tracker.exceptions.*;
import com.rahul.money_tracker.model.User;
import com.rahul.money_tracker.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Locale;
@Service
public class UserService {
 private final UserRepository users; private final UserBalanceService balances; private final PasswordEncoder encoder;
 public UserService(UserRepository users,UserBalanceService balances,PasswordEncoder encoder){this.users=users;this.balances=balances;this.encoder=encoder;}
 @Transactional
 public AuthResponse register(RegisterRequest request){
  String email=request.email().trim().toLowerCase(Locale.ROOT);
  if(users.existsByEmail(email)) throw new UserAlreadyRegisterException("Email is already registered");
  User u=new User(); u.setName(request.name().trim()); u.setEmail(email); u.setPassword(encoder.encode(request.password()));
  u.setRole("USER"); u.setTime(LocalDateTime.now());
  User saved=users.save(u); balances.createOpeningBalance(saved.getId());
  return new AuthResponse(saved.getId(),saved.getName(),saved.getEmail(),saved.getRole(),"Registration successful");
 }
 public AuthResponse login(LoginRequest request){
  User u=users.findByEmailAndDeletedFalse(request.email().trim().toLowerCase(Locale.ROOT))
   .orElseThrow(()->new InvalidCredentialsException("Invalid email or password"));
  if(!encoder.matches(request.password(),u.getPassword())) throw new InvalidCredentialsException("Invalid email or password");
  return new AuthResponse(u.getId(),u.getName(),u.getEmail(),u.getRole(),"Login successful");
 }
 public void requireActiveUser(Long id){
  if(!users.findByIdAndDeletedFalse(id).isPresent()) throw new ResourceNotFoundException("Active user not found: "+id);
 }
}
