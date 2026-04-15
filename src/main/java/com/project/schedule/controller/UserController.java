package com.project.schedule.controller;

import com.project.schedule.dto.UserResponseDto;
import com.project.schedule.entity.User;
import com.project.schedule.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    public final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/create")
    public UserResponseDto createUser(@RequestBody UserResponseDto userDto) {
        return userService.createUser(userDto);
    }
    //fetch all users
    @GetMapping("/fetchAll")
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User with id " + id + " deleted successfully");
    }
}
