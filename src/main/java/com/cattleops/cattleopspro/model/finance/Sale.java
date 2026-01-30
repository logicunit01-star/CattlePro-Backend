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
public class Sale {

    @Id
    private String id;

    private String animalId;
    private Double amount;
    private LocalDate date;
    private String buyer;
    private Double weightAtSale;
}
