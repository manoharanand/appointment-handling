package com.project.schedule.service.auth;

import com.project.schedule.dto.auth.LoginRequestDto;
import com.project.schedule.dto.auth.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto request);
}
