package com.project.schedule.service;

import com.project.schedule.dto.UserResponseDto;
import com.project.schedule.entity.User;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserResponseDto dto);
    User getUserById(Long id);

    List<UserResponseDto> getAllUsers();

    void deleteUser(Long id);
}
