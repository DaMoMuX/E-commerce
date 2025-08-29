package com.ecommerce.backend.repositories;

import com.ecommerce.backend.entities.State;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StateRepository extends JpaRepository<State, Long> {
}
