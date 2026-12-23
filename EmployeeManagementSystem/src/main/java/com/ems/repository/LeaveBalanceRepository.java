package com.ems.repository;

import com.ems.entity.LeaveBalance;
import com.ems.enums.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {
    List<LeaveBalance> findByEmployee_Id(Long employeeId);

    Optional<LeaveBalance> findByEmployee_IdAndLeaveType(
            Long employeeId, LeaveType leaveType);



}
