package com.ecommerce.backend.repositories;

import com.ecommerce.backend.entities.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
