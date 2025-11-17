package com.restcontroller.creatingAPIs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Employee_Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 8)
    private Long Payroll_Id;

    @OneToOne
    @JoinColumn(name = "employeeId", nullable = false)
    @JsonIgnore
    private Employee employee;
    @Column(length = 10)
    private String salary;
    @Column(length = 24)
    private String accountHolderName;
    @Column(length = 16)
    private String accountNumber;
    @Column(length = 24)
    private String bankName;
    @Column(length = 12)
    private String ifscCode;
    @Column(length = 22)
    private String pfNumber;
    @Column(length = 2 )
    private String DeductionRate;
    @Column (length = 5)
    private String deductionAmount;
    @Column(length = 10)
    private String netSalary;







}
