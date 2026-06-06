package com.example.hospital.service;

import com.example.hospital.entity.Patient;
import com.example.hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient getPatient(Long id) {
        return patientRepository.findById(id).orElseThrow();
    }

    public Patient addPatient(Patient patient) {

        log.info("Adding patient: {}", patient.getFullName());

        if (patient.getAge() != null && patient.getAge() > 120) {
            log.warn("Patient age is unusually high: {}", patient.getAge());
        }

        Patient savedPatient = patientRepository.save(patient);

        log.info("Patient saved successfully with id: {}", savedPatient.getId());

        return savedPatient;
    }
}
