package com.restcontroller.creatingAPIs.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data

public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 16)
    private Long id;
    @Column(length = 16)
    private String userId;
    @Column(length = 24)
    private String name;
    @Column(length = 50)
    private String email;
    @Column(length = 100)
    private String password;
    @Column(length = 6)
    private Integer otp;
    @Column(length = 30)
    private LocalDateTime expiry;
}
