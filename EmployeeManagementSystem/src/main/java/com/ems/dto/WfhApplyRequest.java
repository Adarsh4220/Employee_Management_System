
package com.ems.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class WfhApplyRequest {

    private Long employeeId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate wfhDate;

    private String reason;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getWfhDate() {
        return wfhDate;
    }

    public void setWfhDate(LocalDate wfhDate) {
        this.wfhDate = wfhDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
