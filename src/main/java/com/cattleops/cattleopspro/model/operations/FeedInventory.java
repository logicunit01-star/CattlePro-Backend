package com.cattleops.cattleopspro.model.operations;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedInventory {

    @Id
    private String id;

    private String name;
    private Double quantity;
    private Double unitCost;
    private Double reorderLevel;
}
