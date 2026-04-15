package com.project.schedule.dto;

import lombok.Data;

@Data
public class UserResponseDto {
    private Long userId;
    private String username;
    private String email;
    private String password;


//    public UserResponseDto() {
//        this.userId = userId;
//        this.username = username;
//        this.email = email;
//        this.password = password;
//    }

}
