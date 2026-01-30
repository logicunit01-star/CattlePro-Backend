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
public class BirthRecord {

    @Id
    private String id;

    private LocalDate date;
    private Integer count;
    
    @ElementCollection
    @CollectionTable(name = "birth_genders", joinColumns = @JoinColumn(name = "birth_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private List<Gender> genders = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "birth_weights", joinColumns = @JoinColumn(name = "birth_id"))
    @Column(name = "weight")
    private List<Double> weights = new ArrayList<>();

    private String healthStatus;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
}
