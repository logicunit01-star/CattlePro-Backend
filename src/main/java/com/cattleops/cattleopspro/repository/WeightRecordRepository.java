package com.cattleops.cattleopspro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cattleops.cattleopspro.model.livestock.WeightRecord;

@Repository
public interface WeightRecordRepository extends JpaRepository<WeightRecord, String> {}
