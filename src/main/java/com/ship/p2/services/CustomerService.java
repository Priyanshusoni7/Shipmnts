package com.ship.p2.services;

import org.hibernate.annotations.Audited;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ship.p2.dto.request.CreateCustomerDTO;
import com.ship.p2.entities.Customers;
import com.ship.p2.exceptions.ApiException;
import com.ship.p2.repository.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customers save(CreateCustomerDTO createCustomerDTO) {

        String name = createCustomerDTO.getName();

        String category = createCustomerDTO.getCategory();

        String address = createCustomerDTO.getAddress();

        Long opening_balance = createCustomerDTO.getOpening_balance();

        if (name == null || category == null || address == null || opening_balance == null) {
            throw new ApiException("any required field missing", 400);
        }

        if (!category.equals("b2b") && !category.equals("b2c")) {
            throw new ApiException("category not b2b/b2c", 400);
        }

        if (opening_balance < 0) {
            throw new ApiException("opeaning_balance negative", 400);

        }

        if(customerRepo.findByName(name).isPresent()){
            throw new ApiException("customer already exist with name", 409);
        }

        Customers customer = new Customers().builder()
            .name(name)
            .category(category)
            .address(address)
            .opening_balance(opening_balance)
            .build();

        
        Customers saved = customerRepo.save(customer);

        return saved;

    }

}
