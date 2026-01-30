package com.cattleops.cattleopspro.model.operations;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.util.List;
import java.util.ArrayList;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DietPlan {

    @Id
    private String id;

    private String name;

    @Enumerated(EnumType.STRING)
    private ScheduleType scheduleType;
    
    @Column(columnDefinition = "TEXT")
    private String description;

    @ElementCollection
    @CollectionTable(name = "diet_plan_assignments", joinColumns = @JoinColumn(name = "diet_plan_id"))
    @Column(name = "animal_id")
    private List<String> assignedAnimalIds = new ArrayList<>();
}
