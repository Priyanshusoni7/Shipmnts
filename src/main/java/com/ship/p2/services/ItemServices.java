package com.ship.p2.services;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ship.p2.dto.request.CreateItemDTO;
import com.ship.p2.entities.Items;
import com.ship.p2.exceptions.ApiException;
import com.ship.p2.repository.CustomerRepo;
import com.ship.p2.repository.ItemRepo;

@Service
public class ItemServices {

    @Autowired
    private ItemRepo itemRepo;

    public Items save(CreateItemDTO obj) {

        String name = obj.getName();

        Double tax = obj.getTax();

        if (name == null || tax == null) {
            throw new ApiException("name or tax missing", 400);
        }

        if (tax < 0 || tax > 28) {
            throw new ApiException("tax outside 0-28", 400);
        }

        Items item = new Items().builder()
                .name(name)
                .tax(tax)
                .build();

        Items saved = itemRepo.save(item);

        return saved;
    }
}
