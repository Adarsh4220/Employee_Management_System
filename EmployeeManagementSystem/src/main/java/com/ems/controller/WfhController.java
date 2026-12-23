
package com.ems.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ems.dto.WfhApplyRequest;
import com.ems.entity.WfhRequest;
import com.ems.service.WfhService;

@RestController
@RequestMapping("/api/wfh")
public class WfhController {

    private final WfhService wfhService;

    public WfhController(WfhService wfhService) {
        this.wfhService = wfhService;
    }

    // Apply for WFH
    @PostMapping("/apply")
    public WfhRequest applyWfh(
            @RequestBody WfhApplyRequest request) {

        return wfhService.applyWfh(request);
    }

    // Get employee WFH history
    @GetMapping("/employee/{employeeId}")
    public List<WfhRequest> getEmployeeWfh(
            @PathVariable Long employeeId) {

        return wfhService.getEmployeeWfh(employeeId);
    }

    // Approve WFH
    @PutMapping("/{id}/approve")
    public WfhRequest approveWfh(
            @PathVariable Long id) {

        return wfhService.approveWfh(id);
    }

    // Reject WFH
    @PutMapping("/{id}/reject")
    public WfhRequest rejectWfh(
            @PathVariable Long id) {

        return wfhService.rejectWfh(id);
    }
}
