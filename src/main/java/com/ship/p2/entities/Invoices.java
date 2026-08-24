package com.ship.p2.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Entity
public class Invoices {

    @Id
    private String id;


    //fk
    private String customerId;

    @Column(name = "createdAt")
    private LocalDate date;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemList> items;

    String status;
}
