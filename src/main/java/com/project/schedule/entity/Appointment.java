package com.project.schedule.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Appointments")
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String appointeeName;
    private String address;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;

    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "userId", nullable = false)//foreign key login
    private User user;
}
