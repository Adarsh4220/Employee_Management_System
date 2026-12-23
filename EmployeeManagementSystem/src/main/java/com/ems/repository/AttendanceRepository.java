
package com.ems.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEmployee_IdOrderByAttendanceDateDesc(
            Long employeeId);

    Optional<Attendance> findByEmployee_IdAndAttendanceDate(
            Long employeeId, LocalDate attendanceDate);
}
