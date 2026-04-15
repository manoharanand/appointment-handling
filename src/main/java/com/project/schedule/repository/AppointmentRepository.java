package com.project.schedule.repository;

import com.project.schedule.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByActiveTrue();

    List<Appointment> findByUser_UserIdAndAppointmentDateGreaterThanEqual(Long userId, LocalDate now);

//    List<Appointment> findByUser_UserId(Long userId);
}
