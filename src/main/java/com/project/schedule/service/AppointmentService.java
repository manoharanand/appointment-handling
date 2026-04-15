package com.project.schedule.service;

import com.project.schedule.dto.AppointmentRequestDto;
import com.project.schedule.dto.AppointmentResponseDto;
import com.project.schedule.entity.Appointment;

import java.util.List;

public interface AppointmentService {
//    Appointment createAppointment(Appointment appointment);

    List<Appointment> getAll();

    Appointment update(Long id, Appointment appointment);

    void delete(Long id);

    //    --------DTO methods
    AppointmentResponseDto createAppointment(Long userId, AppointmentRequestDto dto);

    List<AppointmentResponseDto> getUpcomingAppointments(Long userId);
}
