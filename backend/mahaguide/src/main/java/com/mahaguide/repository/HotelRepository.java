package com.mahaguide.repository;

import com.mahaguide.model.Hotel;
import com.mahaguide.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByCityAndActiveTrue(City city);
}
