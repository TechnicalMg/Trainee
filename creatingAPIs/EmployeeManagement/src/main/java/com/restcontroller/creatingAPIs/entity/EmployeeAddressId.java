package com.restcontroller.creatingAPIs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data
public class EmployeeAddressId implements Serializable {

    @ManyToOne
    @JoinColumn(name="employeeId", nullable = false)
    private Employee employee;

    @Column(length = 20, nullable = false)
    private String addressType;
}
