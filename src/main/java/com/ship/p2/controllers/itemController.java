package com.ship.p2.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ship.p2.dto.request.CreateItemDTO;
import com.ship.p2.dto.response.ApiResponse;
import com.ship.p2.entities.Items;
import com.ship.p2.repository.CustomerRepo;
import com.ship.p2.services.ItemServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class itemController {

    @Autowired
    private ItemServices itemServices;

    @PostMapping("/item")
    public ResponseEntity<?> createItem(@RequestBody CreateItemDTO createItemDTO) {

        Items data = itemServices.save(createItemDTO);
        
        ApiResponse<Items> res = new ApiResponse<>(
            201,
            data
        );

        return ResponseEntity.ok(res);

    }

}
