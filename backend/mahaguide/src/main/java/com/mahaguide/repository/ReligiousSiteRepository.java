package com.mahaguide.repository;

import com.mahaguide.model.ReligiousSite;
import com.mahaguide.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReligiousSiteRepository extends JpaRepository<ReligiousSite, Long> {
    List<ReligiousSite> findByCityAndActiveTrue(City city);
}
