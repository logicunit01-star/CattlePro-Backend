package com.cattleops.cattleopspro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cattleops.cattleopspro.model.operations.FeedInventory;

@Repository
public interface FeedInventoryRepository extends JpaRepository<FeedInventory, String> {}
