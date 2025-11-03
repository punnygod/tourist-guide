package com.mahaguide.controller;

import com.mahaguide.model.City;
import com.mahaguide.model.State;
import com.mahaguide.repository.CityRepository;
import com.mahaguide.repository.StateRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityRepository cityRepo;
    private final StateRepository stateRepo;

    public CityController(CityRepository cityRepo, StateRepository stateRepo) {
        this.cityRepo = cityRepo;
        this.stateRepo = stateRepo;
    }

    @GetMapping("/{stateId}")
public ResponseEntity<?> getCitiesByState(@PathVariable Long stateId) {
    try {
        State state = stateRepo.findById(stateId)
                .orElseThrow(() -> new RuntimeException("State not found with ID " + stateId));

        List<City> cities = cityRepo.findByStateAndActiveTrue(state);
        return ResponseEntity.ok(cities);
    } catch (Exception e) {
        e.printStackTrace(); // Logs to console
        return ResponseEntity.internalServerError()
                .body("Error fetching cities: " + e.getMessage());
    }
}

}
