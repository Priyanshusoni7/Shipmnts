package com.ship.p2.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ship.p2.dto.request.CreateInvoiceDTO;
import com.ship.p2.entities.Invoices;
import com.ship.p2.services.InvoiceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class InvoiceController {
    @Autowired
    private InvoiceService invoiceService;


    // @PostMapping("/invoice")
    // public ResponseEntity<?> createInvoice(@RequestBody CreateInvoiceDTO createInvoiceDTO) {
        
    //     Invoices data = invoiceService.save(createInvoiceDTO);
    // }
    
}
