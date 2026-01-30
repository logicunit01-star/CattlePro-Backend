package com.cattleops.cattleopspro.model.livestock;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InseminationRecord {

    @Id
    private String id;

    private LocalDate date;
    private LocalDate conceiveDate;
    
    private String sireId;
    private String sireBreed;
    private String breederId;
    private String strawBatchId;
    private String technician;
    private Double cost;

    @Enumerated(EnumType.STRING)
    private InseminationStatus status;

    private LocalDate expectedBirthDate;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
    private String imageUrl;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "birth_record_id")
    private BirthRecord birthRecord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livestock_id")
    @JsonIgnore
    private Livestock livestock;
}

enum InseminationStatus {
    PENDING, CONFIRMED, FAILED, COMPLETED
}
