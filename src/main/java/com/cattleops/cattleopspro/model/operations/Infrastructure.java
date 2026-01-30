package com.cattleops.cattleopspro.model.operations;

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
public class Infrastructure {

    @Id
    private String id;

    private String name;
    private String assetTag;

    @Enumerated(EnumType.STRING)
    private InfrastructureCategory category;

    @Enumerated(EnumType.STRING)
    private InfrastructureStatus status;

    private String location;
    private LocalDate purchaseDate;
    private Double value;
    private String imageUrl;
}
