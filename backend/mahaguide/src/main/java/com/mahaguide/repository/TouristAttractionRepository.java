package com.mahaguide.repository;

import com.mahaguide.model.TouristAttraction;
import com.mahaguide.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TouristAttractionRepository extends JpaRepository<TouristAttraction, Long> {
    List<TouristAttraction> findByCityAndActiveTrue(City city);
}
