package com.cattleops.cattleopspro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.cattleops.cattleopspro.model.operations.*;
import com.cattleops.cattleopspro.repository.*;
import java.util.List;

@Service
public class OperationsService {

    @Autowired
    private FeedInventoryRepository feedRepository;
    
    @Autowired
    private InfrastructureRepository infraRepository;
    
    @Autowired
    private DietPlanRepository dietPlanRepository;

    public List<FeedInventory> getAllFeed() {
        return feedRepository.findAll();
    }

    public FeedInventory saveFeed(FeedInventory feed) {
        return feedRepository.save(feed);
    }

    public FeedInventory updateFeed(String id, FeedInventory feed) {
        if (!feedRepository.existsById(id)) throw new RuntimeException("Feed item not found");
        feed.setId(id);
        return feedRepository.save(feed);
    }
    
    public List<Infrastructure> getAllInfrastructure() {
        return infraRepository.findAll();
    }
    
    public Infrastructure saveInfrastructure(Infrastructure infra) {
        return infraRepository.save(infra);
    }

    public Infrastructure updateInfrastructure(String id, Infrastructure infra) {
        if (!infraRepository.existsById(id)) throw new RuntimeException("Infrastructure not found");
        infra.setId(id);
        return infraRepository.save(infra);
    }
    
    public List<DietPlan> getAllDietPlans() {
        return dietPlanRepository.findAll();
    }
    
    public DietPlan saveDietPlan(DietPlan dietPlan) {
        return dietPlanRepository.save(dietPlan);
    }

    public DietPlan updateDietPlan(String id, DietPlan dietPlan) {
        if (!dietPlanRepository.existsById(id)) throw new RuntimeException("Diet plan not found");
        dietPlan.setId(id);
        return dietPlanRepository.save(dietPlan);
    }

    public void deleteFeed(String id) {
        feedRepository.deleteById(id);
    }

    public void deleteInfrastructure(String id) {
        infraRepository.deleteById(id);
    }

    public void deleteDietPlan(String id) {
        dietPlanRepository.deleteById(id);
    }
}
