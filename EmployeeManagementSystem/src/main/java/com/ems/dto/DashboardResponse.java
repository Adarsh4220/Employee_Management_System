package com.ems.dto;

import java.util.List;

public class DashboardResponse {

    private Long employeeId;
    private String employeeName;
    private String department;
    private String designation;

    private List<LeaveBalanceResponse> leaveBalances;

    private long pendingLeaveRequests;
    private long pendingWfhRequests;

    private List<AttendanceResponse> recentAttendance;
    private long totalWorkingHours;
    public Long getEmployeeId() {
        return employeeId;
    }

    public long getTotalWorkingHours() {
        return totalWorkingHours;
    }

    public void setTotalWorkingHours(long totalWorkingHours) {
        this.totalWorkingHours = totalWorkingHours;
    }

    public List<AttendanceResponse> getRecentAttendance() {
        return recentAttendance;
    }

    public void setRecentAttendance(List<AttendanceResponse> recentAttendance) {
        this.recentAttendance = recentAttendance;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public long getPendingWfhRequests() {
        return pendingWfhRequests;
    }

    public void setPendingWfhRequests(long pendingWfhRequests) {
        this.pendingWfhRequests = pendingWfhRequests;
    }

    public long getPendingLeaveRequests() {
        return pendingLeaveRequests;
    }

    public void setPendingLeaveRequests(long pendingLeaveRequests) {
        this.pendingLeaveRequests = pendingLeaveRequests;
    }

    public List<LeaveBalanceResponse> getLeaveBalances() {
        return leaveBalances;
    }

    public void setLeaveBalances(List<LeaveBalanceResponse> leaveBalances) {
        this.leaveBalances = leaveBalances;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }



    // Generate getters and setters for all fields
}