package com.rahul.money_tracker.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginRequestDTO {

    @NotBlank(message = "Email is required")
    @Email(
        regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
        flags = Pattern.Flag.CASE_INSENSITIVE,
        message = "Please provide a valid email address"
    )
    private String email;

    @NotBlank(message = "Enter your password")
    private String password;
}
