
package com.ems.service;

import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//import javax.transaction.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ems.dto.LeaveApplyRequest;
import com.ems.entity.Employee;
import com.ems.entity.LeaveBalance;
import com.ems.entity.LeaveRequest;
import com.ems.enums.LeaveType;
import com.ems.enums.RequestStatus;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveBalanceRepository;
import com.ems.repository.LeaveRequestRepository;

@Service
public class LeaveService {

    private final EmployeeRepository employeeRepository;
    private final LeaveBalanceRepository balanceRepository;
    private final LeaveRequestRepository leaveRepository;

    public LeaveService(
            EmployeeRepository employeeRepository,
            LeaveBalanceRepository balanceRepository,
            LeaveRequestRepository leaveRepository) {

        this.employeeRepository = employeeRepository;
        this.balanceRepository = balanceRepository;
        this.leaveRepository = leaveRepository;
    }

    // Initialize leave balances for an employee
    private void initializeBalances(Employee employee) {

        Arrays.stream(LeaveType.values()).forEach(type -> {

            Optional<LeaveBalance> existing =
                    balanceRepository.findByEmployee_IdAndLeaveType(
                            employee.getId(), type);

            if (!existing.isPresent()) {

                LeaveBalance balance = new LeaveBalance();

                balance.setEmployee(employee);
                balance.setLeaveType(type);
                balance.setTotalDays(type.getTotalDays());
                balance.setUsedDays(0);

                balanceRepository.save(balance);
            }
        });
    }

    // Apply for leave
//    @Transactional
    public LeaveRequest applyLeave(LeaveApplyRequest request) {

        if (request.getFromDate() == null ||
                request.getToDate() == null ||
                request.getLeaveType() == null ||
                request.getReason() == null ||
                request.getReason().trim().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All leave details are required");
        }

        if (request.getToDate().isBefore(request.getFromDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date cannot be before start date");
        }

        Employee employee = employeeRepository
                .findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"));

        initializeBalances(employee);

        long days = ChronoUnit.DAYS.between(
                request.getFromDate(),
                request.getToDate()) + 1;

        LeaveBalance balance = balanceRepository
                .findByEmployee_IdAndLeaveType(
                        employee.getId(),
                        request.getLeaveType())
                .get();

        if (days > balance.getAvailableDays()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient leave balance");
        }

        LeaveRequest leave = new LeaveRequest();

        leave.setEmployee(employee);
        leave.setLeaveType(request.getLeaveType());
        leave.setFromDate(request.getFromDate());
        leave.setToDate(request.getToDate());
        leave.setReason(request.getReason());
        leave.setStatus(RequestStatus.PENDING);

        return leaveRepository.save(leave);
    }

    // Get employee leave requests
    public List<LeaveRequest> getEmployeeLeaves(Long employeeId) {

        return leaveRepository.findByEmployee_Id(employeeId);
    }

    // Get employee leave balances
//    @Transactional
    public List<LeaveBalance> getLeaveBalances(Long employeeId) {

        Employee employee = employeeRepository
                .findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"));

        initializeBalances(employee);

        return balanceRepository.findByEmployee_Id(employeeId);
    }

    // Approve leave
//    @Transactional
    public LeaveRequest approveLeave(Long leaveId) {

        LeaveRequest leave = leaveRepository
                .findById(leaveId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Leave request not found"));

        if (leave.getStatus() != RequestStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Leave request already processed");
        }

        long days = ChronoUnit.DAYS.between(
                leave.getFromDate(),
                leave.getToDate()) + 1;

        LeaveBalance balance = balanceRepository
                .findByEmployee_IdAndLeaveType(
                        leave.getEmployee().getId(),
                        leave.getLeaveType())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Leave balance not found"));

        if (days > balance.getAvailableDays()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient leave balance for approval");
        }

        balance.setUsedDays(
                balance.getUsedDays() + (int) days);

        balanceRepository.save(balance);

        leave.setStatus(RequestStatus.APPROVED);

        return leaveRepository.save(leave);
    }

    // Reject leave
//    @Transactional
    public LeaveRequest rejectLeave(Long leaveId) {

        LeaveRequest leave = leaveRepository
                .findById(leaveId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Leave request not found"));

        if (leave.getStatus() != RequestStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Leave request already processed");
        }

        leave.setStatus(RequestStatus.REJECTED);

        return leaveRepository.save(leave);
    }
}