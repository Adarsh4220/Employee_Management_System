
package com.ems.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.ems.dto.AttendanceResponse;
import com.ems.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(
            AttendanceService attendanceService) {

        this.attendanceService = attendanceService;
    }

    // Get employee attendance history
    @GetMapping("/employee/{employeeId}")
    public List<AttendanceResponse> getEmployeeAttendance(
            @PathVariable Long employeeId) {

        return attendanceService.getEmployeeAttendance(employeeId);
    }

    // Get attendance by employee ID and date
    @GetMapping("/employee/{employeeId}/date")
    public AttendanceResponse getAttendanceByDate(
            @PathVariable Long employeeId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return attendanceService.getAttendanceByDate(
                employeeId, date);
    }
}
