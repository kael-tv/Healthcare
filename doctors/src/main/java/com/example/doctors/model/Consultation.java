package com.example.doctors.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "consultation")
public class Consultation {

        @Id
        private String id;

        private String patientName;

        private String doctorName;

        private LocalDateTime date;

        private String reason;

        private List<String> symptoms;

        private Prescription prescription;

}
