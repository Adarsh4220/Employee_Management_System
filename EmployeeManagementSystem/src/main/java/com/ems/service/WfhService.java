
package com.ems.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ems.dto.WfhApplyRequest;
import com.ems.entity.Employee;
import com.ems.entity.WfhRequest;
import com.ems.enums.RequestStatus;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.WfhRepository;

@Service
public class WfhService {

    private final EmployeeRepository employeeRepository;
    private final WfhRepository wfhRepository;

    public WfhService(
            EmployeeRepository employeeRepository,
            WfhRepository wfhRepository) {

        this.employeeRepository = employeeRepository;
        this.wfhRepository = wfhRepository;
    }

    // Apply for WFH
    public WfhRequest applyWfh(WfhApplyRequest request) {

        if (request.getEmployeeId() == null ||
                request.getWfhDate() == null ||
                request.getReason() == null ||
                request.getReason().trim().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All WFH details are required");
        }

        if (request.getWfhDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Past dates are not allowed");
        }

        Employee employee = employeeRepository
                .findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"));

        boolean alreadyApplied =
                wfhRepository.existsByEmployee_IdAndWfhDate(
                        employee.getId(),
                        request.getWfhDate());

        if (alreadyApplied) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "WFH request already exists for this date");
        }

        WfhRequest wfh = new WfhRequest();

        wfh.setEmployee(employee);
        wfh.setWfhDate(request.getWfhDate());
        wfh.setReason(request.getReason());
        wfh.setStatus(RequestStatus.PENDING);

        return wfhRepository.save(wfh);
    }

    // Get employee WFH history
    public List<WfhRequest> getEmployeeWfh(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee not found");
        }

        return wfhRepository.findByEmployee_Id(employeeId);
    }

    // Approve WFH
    public WfhRequest approveWfh(Long id) {

        WfhRequest wfh = wfhRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "WFH request not found"));

        if (wfh.getStatus() != RequestStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Request already processed");
        }

        wfh.setStatus(RequestStatus.APPROVED);

        return wfhRepository.save(wfh);
    }

    // Reject WFH
    public WfhRequest rejectWfh(Long id) {

        WfhRequest wfh = wfhRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "WFH request not found"));

        if (wfh.getStatus() != RequestStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Request already processed");
        }

        wfh.setStatus(RequestStatus.REJECTED);

        return wfhRepository.save(wfh);
    }
}
