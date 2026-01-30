package com.cattleops.cattleopspro.model.livestock;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livestock {

    @Id
    private String id; // Using UUID string manually assigned or generated

    @Column(unique = true, nullable = false)
    private String tagId;

    @Enumerated(EnumType.STRING)
    private LivestockSpecies species;

    private String category;
    private String breed;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Double weight;
    private LocalDate dob;
    private LocalDate purchaseDate;
    private Double purchasePrice;

    @Enumerated(EnumType.STRING)
    private LivestockStatus status;

    private String location;
    private String imageUrl;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    private String damId; // Mother
    private String sireId; // Father

    // Relationships
    @OneToMany(mappedBy = "livestock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MedicalRecord> medicalHistory = new ArrayList<>();

    @OneToMany(mappedBy = "livestock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InseminationRecord> breedingHistory = new ArrayList<>();

    @OneToMany(mappedBy = "livestock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WeightRecord> weightHistory = new ArrayList<>();

    @OneToMany(mappedBy = "livestock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MilkRecord> milkProductionHistory = new ArrayList<>();
}
