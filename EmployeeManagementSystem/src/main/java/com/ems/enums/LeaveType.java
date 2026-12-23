package com.ems.enums;

public enum LeaveType {
    PAID_LEAVE(12),
    SICK_LEAVE(6),
    CASUAL_LEAVE(6);

    private final int totalDays;

    LeaveType(int totalDays){
        this.totalDays = totalDays;
    }
    public int getTotalDays() {
        return totalDays;
    }

}
