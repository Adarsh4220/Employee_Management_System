package com.ems.dto;

import com.ems.enums.LeaveType;

public class LeaveBalanceResponse {

    private LeaveType leaveType;
    private int totalDays;
    private int usedDays;
    private int availableDays;

    public LeaveBalanceResponse() {
    }

    public LeaveBalanceResponse(
            LeaveType leaveType,
            int totalDays,
            int usedDays,
            int availableDays) {

        this.leaveType = leaveType;
        this.totalDays = totalDays;
        this.usedDays = usedDays;
        this.availableDays = availableDays;
    }

    public LeaveType getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
    }

    public int getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(int totalDays) {
        this.totalDays = totalDays;
    }

    public int getUsedDays() {
        return usedDays;
    }

    public void setUsedDays(int usedDays) {
        this.usedDays = usedDays;
    }

    public int getAvailableDays() {
        return availableDays;
    }

    public void setAvailableDays(int availableDays) {
        this.availableDays = availableDays;
    }
}
