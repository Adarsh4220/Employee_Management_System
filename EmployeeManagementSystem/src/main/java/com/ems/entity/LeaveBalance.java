package com.ems.entity;


import com.ems.enums.LeaveType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name="leave_balances",uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id","leave_type"}
      )
    )
public class LeaveBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="employee_id", nullable=false)
    @JsonIgnore
    private Employee employee;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_type")

    private LeaveType leaveType;
    private Integer totalDays;
    private Integer usedDays;

    public LeaveBalance() {

    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;

    }
    public LeaveType getLeaveType() {
        return leaveType;
    }
    public void setLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
    }
    public Integer getTotalDays() {
        return totalDays;
    }

    public void setTotalDays(Integer totalDays) {
        this.totalDays = totalDays;
    }

    public Integer getUsedDays() {
        return usedDays;
    }
    public void setUsedDays(Integer usedDays) {
        this.usedDays = usedDays;
    }
    public Integer getAvailableDays() {
        return totalDays - usedDays;
    }


}
