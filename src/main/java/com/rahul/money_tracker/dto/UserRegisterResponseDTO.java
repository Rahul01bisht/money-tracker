package com.rahul.money_tracker.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String role;
    private String message;
    private LocalDateTime time;
}
