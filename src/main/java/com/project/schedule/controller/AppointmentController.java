package com.project.schedule.controller;

import com.project.schedule.dto.AppointmentRequestDto;
import com.project.schedule.dto.AppointmentResponseDto;
import com.project.schedule.entity.Appointment;
import com.project.schedule.entity.User;
import com.project.schedule.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class AppointmentController {

    public final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/api/appointments")
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(appointmentService.getAll());
    }
    //fetch appointments for a given user
    @GetMapping("api/appointments/{id}")
    public ResponseEntity<List<AppointmentResponseDto>> getAppointById(@PathVariable Long id){
        return ResponseEntity.ok(appointmentService.getUpcomingAppointments(id));
    }

    @PostMapping("/api/appointments/{id}/create")
    public ResponseEntity<AppointmentResponseDto> createAppointment(@PathVariable("id") Long userId,@RequestBody AppointmentRequestDto appointment) {
        System.out.println("create appoinement breakpoint");
        AppointmentResponseDto savedAppointment = appointmentService.createAppointment(userId, appointment);
        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }

    @PutMapping("/api/appointments/{id}")
    public ResponseEntity<Appointment> update(
            @PathVariable Long id,
            @RequestBody Appointment appointment) {
        return ResponseEntity.ok(appointmentService.update(id, appointment));
    }
    @DeleteMapping("/api/appointments/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        appointmentService.delete(id);
        return ResponseEntity.ok("Resource with id " + id + " deleted successfully");
    }
    //create appointment for a user
//    @PostMapping("api/users/{userId}/appointments")
//    public ResponseEntity<AppointmentResponseDto> createAppointment(
//            @PathVariable Long userId,
//            @RequestBody AppointmentRequestDto request) {
//        System.out.println("create appointment method called");
//        return ResponseEntity.ok(appointmentService.createAppointment(userId, request));
//    }
}
