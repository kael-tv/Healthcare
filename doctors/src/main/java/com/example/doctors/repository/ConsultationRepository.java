package com.example.doctors.repository;

import com.example.doctors.model.Consultation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ConsultationRepository extends MongoRepository<Consultation, String> {

        List<Consultation> findByDoctorName(String doctorName);

        List<Consultation> findByPatientName(String patientName);
}
