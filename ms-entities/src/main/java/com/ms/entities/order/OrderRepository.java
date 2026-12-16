package com.ms.entities.order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    @Query("""
           SELECT DISTINCT o
           FROM OrderEntity o
           LEFT JOIN FETCH o.orderDetails
           """)
    List<OrderEntity> findAllWithItems();
}
