package com.example.dash.patient.repo;

import com.example.dash.patient.entity.Patient;
import com.example.dash.users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByUser(User user);
}