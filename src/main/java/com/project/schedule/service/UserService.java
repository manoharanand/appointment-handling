package com.project.schedule.service;

import com.project.schedule.dto.UserResponseDto;
import com.project.schedule.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id);

    List<UserResponseDto> getAllUsers();
}
