package com.ems.entity;


import jakarta.persistence.*;

@Entity
@Table(name="employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="emplpoyee_code",unique = true)
    private String employeeCode;

    private String name;

    @Column(unique = true)
    private String email;

    private String department;
    private String designation;

    public Employee() {}

    public Long getId(){
        return id;

    }

    public void setId(Long id){
        this.id = id;
    }
    public String getEmployeeCode(){
        return employeeCode;
    }
    public void setEmployeeCode(String employeeCode){
        this.employeeCode = employeeCode;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getEmail(){
        return email;

    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getDepartment(){
        return department;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public String getDesignation(){
        return designation;
    }
    public void setDesignation(String designation){
        this.designation = designation;
    }



}
