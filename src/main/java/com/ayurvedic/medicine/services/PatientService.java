package com.ayurvedic.medicine.services;

import com.ayurvedic.medicine.entities.Patient;
import com.ayurvedic.medicine.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;


    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }


    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }


    public Patient createPatient(Patient patient, MultipartFile file) {

        try {
            if (file == null || file.isEmpty()) {
                throw new RuntimeException("File is missing!");
            }

            String uploadDir = System.getProperty("user.dir") + "/uploads/";

            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String originalName = file.getOriginalFilename();

            if (originalName == null) {
                throw new RuntimeException("Invalid file name");
            }

            String fileName = UUID.randomUUID() + "_" + originalName;

            File destination = new File(uploadDir + fileName);

            file.transferTo(destination);

            patient.setFaceData(fileName);

        } catch (IOException e) {
            e.printStackTrace(); // 🔥 IMPORTANT for debugging
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }

        return patientRepository.save(patient);
    }
    public Patient updatePatient(Long id, Patient updatedPatient) {
        return patientRepository.findById(id).map(patient -> {
            patient.setName(updatedPatient.getName());
            patient.setBirthday(updatedPatient.getBirthday());
            patient.setGender(updatedPatient.getGender());
            patient.setPhoneNumber(updatedPatient.getPhoneNumber());
            patient.setEmail(updatedPatient.getEmail());
            patient.setAddress(updatedPatient.getAddress());
            patient.setDisease(updatedPatient.getDisease());
            patient.setRegistrationDate(updatedPatient.getRegistrationDate());
            return patientRepository.save(patient);
        }).orElse(null);
    }


    public boolean deletePatient(Long id) {
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            return true;
        }
        return false;
    }
}