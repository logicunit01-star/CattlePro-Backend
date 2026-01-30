package com.cattleops.cattleopspro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.cattleops.cattleopspro.model.livestock.*;
import com.cattleops.cattleopspro.repository.*;
import java.util.List;
import java.util.Optional;

@Service
public class LivestockService {

    @Autowired
    private LivestockRepository livestockRepository;
    
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;
    
    @Autowired
    private InseminationRecordRepository inseminationRecordRepository;
    @Autowired
    private WeightRecordRepository weightRecordRepository;
    @Autowired
    private MilkRecordRepository milkRecordRepository;

    public List<Livestock> getAllLivestock() {
        return livestockRepository.findAll();
    }

    public Livestock saveLivestock(Livestock livestock) {
        return livestockRepository.save(livestock);
    }

    public Optional<Livestock> getLivestockById(String id) {
        return livestockRepository.findById(id);
    }
    
    public MedicalRecord addMedicalRecord(String livestockId, MedicalRecord record) {
        Livestock l = livestockRepository.findById(livestockId).orElseThrow(() -> new RuntimeException("Livestock not found"));
        record.setLivestock(l);
        return medicalRecordRepository.save(record);
    }

    public InseminationRecord addInseminationRecord(String livestockId, InseminationRecord record) {
        Livestock l = livestockRepository.findById(livestockId).orElseThrow(() -> new RuntimeException("Livestock not found"));
        record.setLivestock(l);
        return inseminationRecordRepository.save(record);
    }

    public WeightRecord addWeightRecord(String livestockId, WeightRecord record) {
        Livestock l = livestockRepository.findById(livestockId).orElseThrow(() -> new RuntimeException("Livestock not found"));
        record.setLivestock(l);
        return weightRecordRepository.save(record);
    }

    public MilkRecord addMilkRecord(String livestockId, MilkRecord record) {
        Livestock l = livestockRepository.findById(livestockId).orElseThrow(() -> new RuntimeException("Livestock not found"));
        record.setLivestock(l);
        return milkRecordRepository.save(record);
    }

    public void deleteLivestock(String id) {
        livestockRepository.deleteById(id);
    }
}
