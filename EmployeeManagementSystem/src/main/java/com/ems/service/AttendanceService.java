
package com.ems.service;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.ems.entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ems.dto.AttendanceResponse;
import com.ems.entity.Attendance;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository) {

        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    // Get all attendance records of an employee
    public List<AttendanceResponse> getEmployeeAttendance(
            Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee not found");
        }
      

        List<Attendance> attendanceList =
                attendanceRepository
                        .findByEmployee_IdOrderByAttendanceDateDesc(
                                employeeId);

        return attendanceList.stream()
                .map(attendance -> convertToResponse(attendance))
                .collect(Collectors.toList());
    }

    // Get attendance for a particular date
    public AttendanceResponse getAttendanceByDate(
            Long employeeId, LocalDate date) {

        Attendance attendance = attendanceRepository
                .findByEmployee_IdAndAttendanceDate(
                        employeeId, date)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Attendance record not found"));

        return convertToResponse(attendance);
    }

    // Convert entity into response DTO
    private AttendanceResponse convertToResponse(
            Attendance attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setEmployeeId(
                attendance.getEmployee().getId());

        response.setEmployeeName(
                attendance.getEmployee().getName());

        response.setAttendanceDate(
                attendance.getAttendanceDate());

        response.setLoginTime(
                attendance.getLoginTime());

        response.setLogoutTime(
                attendance.getLogoutTime());

        // Calculate working hours
        if (attendance.getLoginTime() != null &&
                attendance.getLogoutTime() != null) {

            Duration duration = Duration.between(
                    attendance.getLoginTime(),
                    attendance.getLogoutTime());

            long hours = duration.toHours();

            long minutes = duration.toMinutes() % 60;

            response.setWorkingHours(
                    hours + " hours " + minutes + " minutes");

        } else {
            response.setWorkingHours("Not completed");
        }

        return response;
    }
}

