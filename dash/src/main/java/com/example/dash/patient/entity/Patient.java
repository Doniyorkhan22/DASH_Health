package com.example.dash.patient.entity;

import com.example.dash.appointment.entity.Appointment;
import com.example.dash.enums.BloodGroups;
import com.example.dash.enums.GenoType;
import com.example.dash.users.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String phone;

    @Lob //Allergies as a comma-separated string
    private String knowAllergies;

    @Enumerated(EnumType.STRING)
    private BloodGroups bloodGroups;

    @Enumerated(EnumType.STRING)
    private GenoType genoType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appointment> appointments;
}
