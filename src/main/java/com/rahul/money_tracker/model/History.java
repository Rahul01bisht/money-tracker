package com.rahul.money_tracker.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="transactions", indexes=@Index(columnList="userId,time")) @Getter @Setter @NoArgsConstructor
public class History {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long userId;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=10) private TransactionType type;
 @Enumerated(EnumType.STRING) private IncomeCategory incomeCategory;
 @Enumerated(EnumType.STRING) private ExpenseCategory expenseCategory;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal balanceAfter;
 @Column(length=255) private String description;
 @Column(nullable=false) private LocalDateTime time;
 @PrePersist void onCreate(){ if(time==null) time=LocalDateTime.now(); }
}
