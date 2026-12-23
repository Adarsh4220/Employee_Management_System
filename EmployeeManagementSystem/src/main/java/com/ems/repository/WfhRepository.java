
package com.ems.repository;

import java.util.List;

import com.ems.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.entity.WfhRequest;

public interface WfhRepository
        extends JpaRepository<WfhRequest, Long> {

    List<WfhRequest> findByEmployee_Id(Long employeeId);

    boolean existsByEmployee_IdAndWfhDate(
            Long employeeId, java.time.LocalDate wfhDate);
    long countByEmployee_IdAndStatus(
            Long employeeId,
            RequestStatus status
    );
}
