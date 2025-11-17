package com.restcontroller.creatingAPIs.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Employee_Address {

    @EmbeddedId
    private EmployeeAddressId id;

    @OneToOne
    @JoinColumn(name = "employeeId",nullable = false)
    @JsonIgnore
    private Employee employee;
    @Column(length = 24)
    private String country;
    @Column(length = 4)
    private String countryCode;
    @Column(length = 24)
    private String state;
    @Column(length = 24)
    private String city;
    @Column(length = 16)
    private String street;
    @Column(length = 10)
    private String buildingNo;
    @Column(length = 10)
    private String postal_code;

}
