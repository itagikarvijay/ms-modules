package com.order.service.controller;

import com.order.service.dto.OrderDTO;
import com.order.service.record.OrderRecord;
import com.order.service.service.OrderService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class Order {

    private static final Logger logger = LogManager.getLogger(Order.class);

    private final OrderService orderService;

    Order(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderRecord>> getOrders() {
        logger.info ("Fetching all orders from the database");
        return ResponseEntity.ok(orderService.getAllOrders ());
    }

    @PostMapping("/createOrder")
    public String getProd(@RequestBody OrderDTO orderDTO){
        logger.info ("Entering create order:: {}", orderDTO.toString ());
        logger.debug ("Debugging create order:: {}", orderDTO.toString ());
        return orderService.createOrder (orderDTO);
    }
}
