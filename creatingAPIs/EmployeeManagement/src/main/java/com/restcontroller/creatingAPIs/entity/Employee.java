package com.restcontroller.creatingAPIs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "employee")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 6,unique = true)
    private Long employeeId;
    @Column(length = 6,unique = true)
    private String employeeCode;
    @Column(length =50)
    private String email;
    @Column(length = 24)
    private String firstName;
    @Column(length = 24)
    private String lastName;
    @Column(length = 10)
    private String dob;
    @Column(length =15)
    private String phone_no;
    @Column(length = 10)
    private String gender;
    @Column(length = 50)
    private String fatherName;
    @Column(length = 15)
    private String maritalStatus;


    @OneToOne(mappedBy = "employee",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @ToString.Exclude
    private Employee_Job jobInfo;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Employee_Address employeeAddress;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Employee_Payroll payrollInfo;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Employee_Docs employeeDocs;

//    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
//    @ToString.Exclude
//    @JsonIgnore
//    private List<EmployeeAssignment> assignments;
}