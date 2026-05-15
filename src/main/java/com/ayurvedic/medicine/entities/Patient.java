package com.ayurvedic.medicine.entities;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private LocalDate birthday;

    private String gender;

    private String phoneNumber;

    private String email;

    private String address;

    private String disease;

    @CreationTimestamp
    private LocalDate registrationDate;

    private String faceData;
}