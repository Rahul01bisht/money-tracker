package com.rahul.money_tracker.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="users") @Getter @Setter @NoArgsConstructor
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String password;
 @Column(nullable=false) private String role="USER";
 @Column(nullable=false) private boolean deleted=false;
 private LocalDateTime deletedAt;
 @Column(nullable=false) private LocalDateTime time=LocalDateTime.now();
}
