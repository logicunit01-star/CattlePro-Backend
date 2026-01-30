package com.cattleops.cattleopspro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cattleops.cattleopspro.model.operations.*;
import com.cattleops.cattleopspro.service.OperationsService;
import java.util.List;

@RestController
@RequestMapping("/api/operations")
@CrossOrigin(origins = "*")
public class OperationsController {

    @Autowired
    private OperationsService operationsService;

    @GetMapping("/feed")
    public List<FeedInventory> getAllFeed() {
        return operationsService.getAllFeed();
    }

    @PostMapping("/feed")
    public FeedInventory createFeed(@RequestBody FeedInventory feed) {
        return operationsService.saveFeed(feed);
    }

    @PutMapping("/feed/{id}")
    public FeedInventory updateFeed(@PathVariable String id, @RequestBody FeedInventory feed) {
        return operationsService.updateFeed(id, feed);
    }

    @GetMapping("/infrastructure")
    public List<Infrastructure> getAllInfrastructure() {
        return operationsService.getAllInfrastructure();
    }

    @PostMapping("/infrastructure")
    public Infrastructure createInfrastructure(@RequestBody Infrastructure infra) {
        return operationsService.saveInfrastructure(infra);
    }

    @PutMapping("/infrastructure/{id}")
    public Infrastructure updateInfrastructure(@PathVariable String id, @RequestBody Infrastructure infra) {
        return operationsService.updateInfrastructure(id, infra);
    }

    @GetMapping("/diet-plans")
    public List<DietPlan> getAllDietPlans() {
        return operationsService.getAllDietPlans();
    }

    @PostMapping("/diet-plans")
    public DietPlan createDietPlan(@RequestBody DietPlan dietPlan) {
        return operationsService.saveDietPlan(dietPlan);
    }

    @PutMapping("/diet-plans/{id}")
    public DietPlan updateDietPlan(@PathVariable String id, @RequestBody DietPlan dietPlan) {
        return operationsService.updateDietPlan(id, dietPlan);
    }

    @DeleteMapping("/feed/{id}")
    public void deleteFeed(@PathVariable String id) {
        operationsService.deleteFeed(id);
    }

    @DeleteMapping("/infrastructure/{id}")
    public void deleteInfrastructure(@PathVariable String id) {
        operationsService.deleteInfrastructure(id);
    }

    @DeleteMapping("/diet-plans/{id}")
    public void deleteDietPlan(@PathVariable String id) {
        operationsService.deleteDietPlan(id);
    }
}
