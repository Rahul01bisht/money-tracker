package com.rahul.money_tracker.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="balances", uniqueConstraints=@UniqueConstraint(columnNames="userId")) @Getter @Setter @NoArgsConstructor
public class Balance {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private Long userId;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal balance=BigDecimal.ZERO;
}
