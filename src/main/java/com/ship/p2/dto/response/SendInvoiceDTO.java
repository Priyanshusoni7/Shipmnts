package com.ship.p2.dto.response;


import java.time.LocalDate;
import java.util.List;

import com.ship.p2.entities.ItemList;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class SendInvoiceDTO {

    private String id;
    private String customerId;

    private LocalDate date;

    private List<ItemList> items;

    private Long net_total;
    private Long total_tax;

    private Long grand_total;

    private Long unpaid_amount;
    

}
