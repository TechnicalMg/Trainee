package com.restcontroller.creatingAPIs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Employee_Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 8)
    private Long Job_Id;

    @OneToOne
    @JoinColumn(name= "employeeId", nullable = false)
    @JsonIgnore
    private Employee employee;

    @Column(length =24)
    private String department;
    @Column(length = 24)
    private String manager;
    @Column(length = 10)
    private String dateOfJoining;
    @Column(length = 12)
    private String employementType;
    @Column(length = 24)
    private String designation;
    @Column(length = 50)
    private String organization;
    @Column(length = 50)
    private String workLocation;




}
