package com.example.doctors.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

        private String medication;

        private String dosage;

        private String duration;
}