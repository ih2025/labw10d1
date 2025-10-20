package com.ironhack.labw10d1.repositories;

import com.ironhack.labw10d1.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {
    // Consultas personalizadas opcionales
}
