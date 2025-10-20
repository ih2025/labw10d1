package com.ironhack.labw10d1.repositories;

import com.ironhack.labw10d1.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {
    // Consultas personalizadas opcionales
}
