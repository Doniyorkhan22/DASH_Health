package com.example.dash.appointment.dto;

import com.example.dash.doctor.dto.DoctorDto;
import com.example.dash.enums.AppointmentStatus;
import com.example.dash.patient.dto.PatientDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.bridge.IMessage;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppointmentDto {

    private Long id;

    @NotNull(message = "Doctor ID is required for booking")
    private Long doctorId;

    private String purposeOfConsultation;

    private String initialSymptoms;

    @NotNull(message = "StartTime is required for the appointment")
    @Future(message = "Appointment must be scheduled for a future date and time")
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String meetingLink;

    private AppointmentStatus appointmentStatus;

    private DoctorDto doctor;
    private PatientDto patient;

}
