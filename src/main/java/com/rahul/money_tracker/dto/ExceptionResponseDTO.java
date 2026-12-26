package com.rahul.money_tracker.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionResponseDTO {
    private int statusCode;
    private String error;
    private String message;
    private LocalDateTime time;
}
