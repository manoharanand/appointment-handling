package com.project.schedule.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentRequestDto {
    private String appointeeName;
    private String address;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;


}
