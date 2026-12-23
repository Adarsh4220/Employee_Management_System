package com.ems.controller;

import com.ems.dto.LeaveApplyRequest;
import com.ems.entity.LeaveBalance;
import com.ems.entity.LeaveRequest;
import com.ems.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService){
        this.leaveService = leaveService;
    }

    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveApplyRequest request){
        return leaveService.applyLeave(request);
    }

    //get employee leave request

    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getEmployeeLeaves(
            @PathVariable Long employeeId) {

        return leaveService.getEmployeeLeaves(employeeId);
    }
    // Get leave balances
    @GetMapping("/balance/{employeeId}")
    public List<LeaveBalance> getLeaveBalances(
            @PathVariable Long employeeId) {

        return leaveService.getLeaveBalances(employeeId);
    }
    // Approve leave
    @PutMapping("/{leaveId}/approve")
    public LeaveRequest approveLeave(
            @PathVariable Long leaveId) {

        return leaveService.approveLeave(leaveId);
    }

    // Reject leave
    @PutMapping("/{leaveId}/reject")
    public LeaveRequest rejectLeave(
            @PathVariable Long leaveId) {

        return leaveService.rejectLeave(leaveId);
    }



}
