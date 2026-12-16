package com.product.service.service;

import com.ms.entities.product.ProductEntity;
import com.product.service.dto.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public static ProductDTO toDTO(ProductEntity product) {
        System.out.println("ProductDTO---1");
        return new ProductDTO(
                product.getId(),
                product.getName (),
                product.getUnitPrice (),
                product.getInventories (),
                product.getProductSuppliers ()
        );
    }

    public static ProductEntity toEntity(ProductDTO dto) {
//        return new Product (
//            dto.getId(),
//            dto.getName (),
//            "Electronics",
//            dto.getQuantity (),
//            dto.getUnitPrice (),
//            dto.getSuppliers ()
//        );
        return null;
    }
}

