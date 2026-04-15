package com.project.schedule.service;

import com.project.schedule.dto.AppointmentRequestDto;
import com.project.schedule.dto.AppointmentResponseDto;
import com.project.schedule.entity.Appointment;
import com.project.schedule.entity.User;
import com.project.schedule.exception.ResourceNotFoundException;
import com.project.schedule.repository.AppointmentRepository;
import com.project.schedule.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class AppointmentServiceImpl implements AppointmentService{
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    public Appointment create(Appointment appointment) {
        Optional<User> user = Optional.ofNullable(userRepository.findByEmail(appointment.getUser().getEmail())
                .orElseThrow(() -> new RuntimeException("User not found exception")));
        appointment.setUser(user.get());
        Appointment saveAppointment = appointmentRepository.save(appointment);
//        log.info("savedAppointment: {}", saveAppointment);
        return saveAppointment;
    }



    @Override
    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment update(Long id, Appointment appointment) {
        //first find whether the Id exists or not, if it exist
        Appointment existingAppointment = appointmentRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Appointment not found"));

        existingAppointment.setAppointeeName(appointment.getAppointeeName());
        existingAppointment.setAddress(appointment.getAddress());
        existingAppointment.setAppointmentDate(appointment.getAppointmentDate());
        existingAppointment.setAppointmentTime(appointment.getAppointmentTime());
        existingAppointment.setActive(appointment.isActive());

        return appointmentRepository.save(existingAppointment);
    }

    @Override
    public void delete(Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Resource not found/already deleted"));
        if(appointment == null)
            appointmentRepository.delete(appointment);
    }

//    --------DTO methods
@Override
public AppointmentResponseDto createAppointment(Long userId, AppointmentRequestDto dto) {

    User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found" + userId));

    Appointment appointment = new Appointment();
    appointment.setAppointeeName(dto.getAppointeeName());
    appointment.setAddress(dto.getAddress());
    appointment.setAppointmentDate(dto.getAppointmentDate());
    appointment.setAppointmentTime(dto.getAppointmentTime());
    appointment.setUser(user);

    Appointment saved = appointmentRepository.save(appointment);
    return mapToResponseDto(saved);

}

    @Override
    public List<AppointmentResponseDto> getUpcomingAppointments(Long userId) {
        //check userId availability
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User id not found");
        }
        System.out.println("Service method executed");
        List<Appointment> appointments = appointmentRepository.findByUser_UserIdAndAppointmentDateGreaterThanEqual(
                userId, LocalDate.now());

//        List<Appointment> appointments = appointmentRepository.findByUser_UserId(userId);
        return appointments.stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    private AppointmentResponseDto mapToResponseDto(Appointment appointment) {
        AppointmentResponseDto dto = new AppointmentResponseDto();
        dto.setId(appointment.getId());
        dto.setAppointeeName(appointment.getAppointeeName());
        dto.setAddress(appointment.getAddress());
        dto.setAppointmentDate(appointment.getAppointmentDate());
        dto.setAppointmentTime(appointment.getAppointmentTime());
        dto.setActive(appointment.isActive());
        return dto;
}

}
