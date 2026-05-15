package com.ayurvedic.medicine.repositories;

import com.ayurvedic.medicine.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {


    List<Patient> findByNameContainingIgnoreCase(String name);


    List<Patient> findByDiseaseContainingIgnoreCase(String disease);


    List<Patient> findByGender(String gender);
}