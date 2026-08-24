package com.ship.p2.dto.request;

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
public class CreateInvoiceDTO {

    private String id;

    private String customer_id;
    
    private LocalDate date;

    List<ItemList> items;
}
