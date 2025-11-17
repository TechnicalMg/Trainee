package com.restcontroller.creatingAPIs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "departments")
@Data
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id" , length = 6)
    private Long departmentId;

    @Column(name = "department_name", nullable = false, unique = true, length = 24)
    private String departmentName;

}
