package com.ems.service;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ems.dto.AttendanceResponse;
import com.ems.dto.DashboardResponse;
import com.ems.dto.LeaveBalanceResponse;
import com.ems.entity.Attendance;
import com.ems.entity.Employee;
import com.ems.entity.LeaveBalance;
import com.ems.enums.RequestStatus;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveBalanceRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.WfhRepository;

@Service
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final WfhRepository wfhRepository;
    private final AttendanceRepository attendanceRepository;

    public DashboardService(
            EmployeeRepository employeeRepository,
            LeaveBalanceRepository leaveBalanceRepository,
            LeaveRequestRepository leaveRequestRepository,
            WfhRepository wfhRepository,
            AttendanceRepository attendanceRepository) {

        this.employeeRepository = employeeRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.wfhRepository = wfhRepository;
        this.attendanceRepository = attendanceRepository;
    }

    public DashboardResponse getDashboard(Long employeeId) {

        // 1. Get employee
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        DashboardResponse response = new DashboardResponse();

        response.setEmployeeId(employee.getId());
        response.setEmployeeName(employee.getName());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());

        // 2. Get leave balances
        List<LeaveBalance> balances =
                leaveBalanceRepository.findByEmployee_Id(employeeId);

        List<LeaveBalanceResponse> balanceResponses =
                balances.stream()
                        .map(balance -> new LeaveBalanceResponse(
                                balance.getLeaveType(),
                                balance.getTotalDays(),
                                balance.getUsedDays(),
                                balance.getAvailableDays()
                        ))
                        .collect(Collectors.toList());

        response.setLeaveBalances(balanceResponses);

        // 3. Count pending leave requests
        long pendingLeaves =
                leaveRequestRepository.countByEmployee_IdAndStatus(
                        employeeId, RequestStatus.PENDING);

        response.setPendingLeaveRequests(pendingLeaves);

        // 4. Count pending WFH requests
        long pendingWfh =
                wfhRepository.countByEmployee_IdAndStatus(
                        employeeId, RequestStatus.PENDING);

        response.setPendingWfhRequests(pendingWfh);

        // 5. Get attendance records
        List<Attendance> attendanceList =
                attendanceRepository
                        .findByEmployee_IdOrderByAttendanceDateDesc(employeeId);

        // Show the latest 5 records
        List<Attendance> recentRecords = attendanceList.stream()
                .limit(5)
                .collect(Collectors.toList());

        List<AttendanceResponse> attendanceResponses =
                recentRecords.stream()
                        .map(attendance -> convertAttendance(attendance))
                        .collect(Collectors.toList());

        response.setRecentAttendance(attendanceResponses);

        // 6. Calculate total completed working hours
        long totalMinutes = attendanceList.stream()
                .filter(a -> a.getLoginTime() != null
                        && a.getLogoutTime() != null)
                .mapToLong(a -> Duration.between(
                        a.getLoginTime(),
                        a.getLogoutTime()
                ).toMinutes())
                .filter(minutes -> minutes >= 0)
                .sum();

        response.setTotalWorkingHours(totalMinutes / 60);

        return response;
    }

    private AttendanceResponse convertAttendance(Attendance attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setEmployeeId(attendance.getEmployee().getId());
        response.setEmployeeName(attendance.getEmployee().getName());
        response.setAttendanceDate(attendance.getAttendanceDate());
        response.setLoginTime(attendance.getLoginTime());
        response.setLogoutTime(attendance.getLogoutTime());

        if (attendance.getLoginTime() != null
                && attendance.getLogoutTime() != null) {

            Duration duration = Duration.between(
                    attendance.getLoginTime(),
                    attendance.getLogoutTime()
            );

            long hours = duration.toHours();
            long minutes = duration.toMinutes() % 60;

            response.setWorkingHours(
                    hours + " hours " + minutes + " minutes"
            );

        } else {
            response.setWorkingHours("Not completed");
        }

        return response;
    }
}