package com.ironhack.labw10d1.repositories;

import com.ironhack.labw10d1.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    // Aquí puedes añadir consultas personalizadas si quieres
}
