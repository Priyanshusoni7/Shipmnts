package com.ship.p2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ship.p2.entities.Items;

public interface ItemRepo extends JpaRepository<Items, String> {

}
