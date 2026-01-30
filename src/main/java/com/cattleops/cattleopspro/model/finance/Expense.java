package com.cattleops.cattleopspro.model.finance;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Expense {

    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;

    private Double amount;
    private LocalDate date;
    private String description;
    
    private String relatedAnimalId; // Optional link to livestock
}
