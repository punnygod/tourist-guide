package com.mahaguide.controller;

import com.mahaguide.*;
import com.mahaguide.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/places")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class PlaceController {

    private final TouristAttractionRepository attractionRepo;
    private final HotelRepository hotelRepo;
    private final ReligiousSiteRepository religiousRepo;

    public PlaceController(
            TouristAttractionRepository attractionRepo,
            HotelRepository hotelRepo,
            ReligiousSiteRepository religiousRepo) {
        this.attractionRepo = attractionRepo;
        this.hotelRepo = hotelRepo;
        this.religiousRepo = religiousRepo;
    }

    @GetMapping("/{type}/{id}")
    public ResponseEntity<?> getPlaceDetails(@PathVariable String type, @PathVariable Long id) {
        Optional<?> place = switch (type.toLowerCase()) {
            case "attraction" -> attractionRepo.findById(id);
            case "hotel" -> hotelRepo.findById(id);
            case "religious" -> religiousRepo.findById(id);
            default -> Optional.empty();
        };

        return place.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
