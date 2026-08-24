package com.ship.p2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ship.p2.entities.Invoices;

public interface InvoiceRepo extends JpaRepository<Invoices, String> {
    Optional<Invoices> findByCustomerId(String customerId);
}   
