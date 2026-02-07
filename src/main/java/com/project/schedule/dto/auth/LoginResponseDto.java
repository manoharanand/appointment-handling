package com.project.schedule.dto.auth;

import lombok.Data;

import java.util.SplittableRandom;

@Data
public class LoginResponseDto {

    private String token;
    private Long userId;
    private String username;
    private String email;
}
