package com.ayurvedic.medicine.services;

import com.ayurvedic.medicine.entities.Admin;
import com.ayurvedic.medicine.repositories.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;


    public Optional<Admin> getAdminByEmail(String email) {
        return adminRepository.findByEmail(email);
    }


    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }


    public Admin updateAdmin(Long id, Admin updatedAdmin) {
        return adminRepository.findById(id).map(admin -> {
            admin.setName(updatedAdmin.getName());
            admin.setEmail(updatedAdmin.getEmail());
            admin.setPassword(updatedAdmin.getPassword());
            return adminRepository.save(admin);
        }).orElse(null);
    }


    public boolean deleteAdmin(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
            return true;
        }
        return false;
    }
}