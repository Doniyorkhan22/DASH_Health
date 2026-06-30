package com.example.dash.doctor.repo;

import com.example.dash.doctor.entity.Doctor;
import com.example.dash.enums.Specialization;
import com.example.dash.users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.print.Doc;
import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByUser(User user);

    List<Doctor> findBySpecialization(Specialization specialization);
}