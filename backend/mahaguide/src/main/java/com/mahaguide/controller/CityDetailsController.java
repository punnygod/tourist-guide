package com.mahaguide.controller;

import com.mahaguide.model.*;
import com.mahaguide.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/city-details")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class CityDetailsController {

    private final CityRepository cityRepo;
    private final TouristAttractionRepository attractionRepo;
    private final HotelRepository hotelRepo;
    private final ReligiousSiteRepository siteRepo;

    public CityDetailsController(CityRepository cityRepo,
                                 TouristAttractionRepository attractionRepo,
                                 HotelRepository hotelRepo,
                                 ReligiousSiteRepository siteRepo) {
        this.cityRepo = cityRepo;
        this.attractionRepo = attractionRepo;
        this.hotelRepo = hotelRepo;
        this.siteRepo = siteRepo;
    }

    @GetMapping("/{cityId}")
    public ResponseEntity<Map<String, Object>> getCityDetails(@PathVariable Long cityId) {
        Optional<City> cityOpt = cityRepo.findById(cityId);
        if (cityOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "City not found"));
        }

        City city = cityOpt.get();
        Map<String, Object> response = new HashMap<>();
        response.put("city", city);
        response.put("touristAttractions", attractionRepo.findByCityAndActiveTrue(city));
        response.put("hotels", hotelRepo.findByCityAndActiveTrue(city));
        response.put("religiousSites", siteRepo.findByCityAndActiveTrue(city));

        return ResponseEntity.ok(response);
    }
}