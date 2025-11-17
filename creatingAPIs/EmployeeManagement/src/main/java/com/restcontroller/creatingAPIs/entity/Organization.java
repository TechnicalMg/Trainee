package com.restcontroller.creatingAPIs.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "organizations")
@Data

public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "organization_id", length = 6)
    private Long organizationId;

    @Column(name = "organization_name", nullable = false, unique = true, length = 50)
    private String organizationName;

}
