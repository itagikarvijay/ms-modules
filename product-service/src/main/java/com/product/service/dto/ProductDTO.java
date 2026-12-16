package com.product.service.dto;

import com.ms.entities.inventory.InventoryEntity;
import com.ms.entities.product.ProductSupplier;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private double unitPrice;
    private List<InventoryEntity> inventories;
    private List<ProductSupplier> suppliers;

    @Override
    public String toString () {
        return "ProductDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", unitPrice=" + unitPrice +
                '}';
    }
}
