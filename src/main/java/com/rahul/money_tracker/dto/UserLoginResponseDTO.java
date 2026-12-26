package com.rahul.money_tracker.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String message;
    private String role;
}
