package com.ship.p2.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ship.p2.dto.request.CreateCustomerDTO;
import com.ship.p2.dto.response.ApiResponse;
import com.ship.p2.entities.Customers;
import com.ship.p2.exceptions.ApiException;
import com.ship.p2.repository.CustomerRepo;
import com.ship.p2.services.CustomerService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerRepo customerRepo;


    @PostMapping("/customer")
    public ResponseEntity<?> createCustomer(@RequestBody CreateCustomerDTO createCustomerDTO) {

        Customers data = customerService.save(createCustomerDTO);

        ApiResponse<Customers> res = new ApiResponse<>(
                201,
                data);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<?> findCustomerById(@PathVariable("id") String id ) {
        Optional<Customers> dataOpt = customerRepo.findById(id);
        
        if(dataOpt.isEmpty()){
            throw new ApiException("Customer doesnot  exist wiht id "+ id, 404);
        }

        ApiResponse<Customers> res = new ApiResponse<>(
                200,
                dataOpt.get());

                return ResponseEntity.ok(res);
    }


    

}
