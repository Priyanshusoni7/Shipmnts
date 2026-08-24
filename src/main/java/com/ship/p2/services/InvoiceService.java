package com.ship.p2.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ship.p2.dto.request.CreateInvoiceDTO;
import com.ship.p2.dto.response.SendInvoiceDTO;
import com.ship.p2.entities.*;
import com.ship.p2.exceptions.ApiException;
import com.ship.p2.repository.CustomerRepo;
import com.ship.p2.repository.InvoiceRepo;
import com.ship.p2.repository.ItemRepo;

import jakarta.persistence.criteria.CriteriaBuilder.In;

@Service
public class InvoiceService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private ItemRepo itemRepo;

    @Autowired
    private InvoiceRepo invoiceRepo;

    // public SendInvoiceDTO save(CreateInvoiceDTO createInvoiceDTO) {

    //     String id = createInvoiceDTO.getId();

    //     String customer_id = createInvoiceDTO.getCustomer_id();

    //     LocalDate date = createInvoiceDTO.getDate();

    //     List<ItemList> items = createInvoiceDTO.getItems();

    //     if (id == null || customer_id == null || date == null || items == null) {
    //         throw new ApiException("required field missing", 400);
    //     }

    //     if (items.isEmpty()) {
    //         throw new ApiException("items empty", 400);
    //     }

    //     Optional<Invoices> invoice = invoiceRepo.findById(id);
    //     if(invoice.isPresent()){
    //         throw new ApiException("an invoice with that " + id + " already exist" , 409);
    //     }

    //     Optional<Customers> customer = customerRepo.findById(customer_id);
    //     if(customer.isEmpty()){
    //         throw new ApiException(customer_id + " or any does not exist", 404);
    //     }


    //     int n = items.size();
    //     for(int i=0; i<n; i++){
    //         ItemList item = items.get(i);

    //         Optional<Items> itemOpt = itemRepo.findById(item.getItem_id());


    //         if(itemOpt.isEmpty())
    //         {
    //             throw new ApiException(item.getItem_id() + " or any does not exist", 404);

    //         }

    //         if(item.getQty() < 1){
    //             throw new ApiException("qty below 1", 400);
    //         }

    //         if(item.getUnit_price() < 0){
    //             throw new ApiException("unit_price negative", 400);
    //         }
    //     }

    //     Invoices invoiceData = new Invoices().builder()
    //             .id(id)
    //             .customerId(customer_id)
    //             .date(date)
    //             .items(items)
    //             .status("draft")
    //             .build();

    //     Invoices saved = invoiceRepo.save(invoiceData);

    //     SendInvoiceDTO res=  new SendInvoiceDTO().builder()
    //             .id(saved.getId())
    //             .customerId(saved.getCustomerId())
    //             .date(saved.getDate())
    //             .items(saved.getItems())
    //             .build();

    //     Long net_total = 0L ;
    //         Long total_tax; 

    //     for(int i=0; i<n ; i++){
    //         ItemList item = items.get(i);
    //         Long unit_price =  item.getUnit_price();
    //         Long qty = item.getQty();
    //         net_total += unit_price * qty;

    //         Items itemData = itemRepo.findById(item.getItem_id()).get();
    //         long tax = (long) (itemData.getTax());
    //         total_tax  += (net_total * ((Long)itemData.getTax())) / 100;

    //     }
    // }
}
