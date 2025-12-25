package com.project.schedule.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentResponseDto {
    private Long id;
    private String appointeeName;
    private String address;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private boolean active;
}
