package com.ayurvedic.medicine.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String specialization;

    private String phoneNumber;

    private String email;

    private String address;

    private int experienceYears;

    @Column(unique = true, nullable = false)
    private String licenseNumber;

}