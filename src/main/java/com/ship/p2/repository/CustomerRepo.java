package com.ship.p2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ship.p2.entities.Customers;

public interface CustomerRepo extends JpaRepository<Customers, String> {
    Optional<Customers> findByName(String name);
}
