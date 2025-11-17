package com.restcontroller.creatingAPIs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Entity
@Data
public class Employee_Docs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 8)
    private Long Document_Id;

    @OneToOne
    @JoinColumn(name = "employeeId",nullable = false)
    @JsonIgnore
    private Employee employee;

    @Column(length = 12)
    private String aadharNo;

    @Column(length = 10)
    private String panNumber;

    private String offerLetter;
    private String idProof;
}

