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
public class MilkRecord {

    @Id
    private String id;

    private LocalDate date;
    
    @Enumerated(EnumType.STRING)
    private MilkSession session;
    
    private Double quantity;
    private Double fatContent;
    
    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livestock_id")
    @JsonIgnore
    private Livestock livestock;
}

enum MilkSession {
    MORNING, EVENING
}
