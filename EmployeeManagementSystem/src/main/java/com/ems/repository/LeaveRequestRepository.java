package com.ems.repository;

import com.ems.entity.LeaveRequest;
import com.ems.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployee_Id(Long employeeId);
    long countByEmployee_IdAndStatus(
            Long employeeId,
            RequestStatus status
    );
}
