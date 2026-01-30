package com.cattleops.cattleopspro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cattleops.cattleopspro.model.livestock.*;
import com.cattleops.cattleopspro.service.LivestockService;
import java.util.List;

@RestController
@RequestMapping("/api/livestock")
@CrossOrigin(origins = "*") // Allow all origins for dev
public class LivestockController {

    @Autowired
    private LivestockService livestockService;

    @GetMapping
    public List<Livestock> getAllLivestock() {
        return livestockService.getAllLivestock();
    }

    @PostMapping
    public Livestock createLivestock(@RequestBody Livestock livestock) {
        return livestockService.saveLivestock(livestock);
    }
    
    @PostMapping("/{id}/medical-records")
    public MedicalRecord addMedicalRecord(@PathVariable String id, @RequestBody MedicalRecord record) {
        return livestockService.addMedicalRecord(id, record);
    }

    @PostMapping("/{id}/breeding-records")
    public InseminationRecord addInseminationRecord(@PathVariable String id, @RequestBody InseminationRecord record) {
        return livestockService.addInseminationRecord(id, record);
    }

    @PostMapping("/{id}/weight-records")
    public WeightRecord addWeightRecord(@PathVariable String id, @RequestBody WeightRecord record) {
        return livestockService.addWeightRecord(id, record);
    }

    @PostMapping("/{id}/milk-records")
    public MilkRecord addMilkRecord(@PathVariable String id, @RequestBody MilkRecord record) {
        return livestockService.addMilkRecord(id, record);
    }
    @DeleteMapping("/{id}")
    public void deleteLivestock(@PathVariable String id) {
        livestockService.deleteLivestock(id);
    }
}
