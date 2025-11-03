package com.mahaguide.repository;

import com.mahaguide.model.City;
import com.mahaguide.model.State;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CityRepository extends JpaRepository<City, Long> {
    List<City> findByStateAndActiveTrue(State state);
}
