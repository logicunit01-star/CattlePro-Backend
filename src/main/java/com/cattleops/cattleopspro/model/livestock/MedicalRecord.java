package com.cattleops.cattleopspro.model.livestock;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;
import java.time.LocalTime;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    private String id;

    private LocalDate date;
    private LocalTime time;

    @Enumerated(EnumType.STRING)
    private MedicalRecordType type;

    private String medicineName;
    private String doctorName;
    private Double cost;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    private LocalDate nextDueDate;
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livestock_id")
    @JsonIgnore
    private Livestock livestock;
}

enum MedicalRecordType {
    VACCINATION, TREATMENT, CHECKUP, INJURY
}
