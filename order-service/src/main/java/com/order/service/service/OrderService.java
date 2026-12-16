package com.order.service.service;

import com.ms.entities.order.OrderDetailEntity;
import com.ms.entities.order.OrderEntity;
import com.ms.entities.service.OrderStatus;
import com.order.service.dto.OrderDTO;
import com.order.service.record.OrderDetailRecord;
import com.order.service.record.OrderRecord;
import com.ms.entities.order.OrderRepository;
import jakarta.transaction.Transactional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class OrderService {

    private static final Logger logger = LogManager.getLogger (OrderService.class);

    private final OrderRepository orderRepository;
    private final WebClient webClient;

    OrderService (OrderRepository orderRepository, WebClient.Builder builder) {
        this.orderRepository = orderRepository;
        this.webClient = builder.baseUrl ("http://172.29.80.1:8182/api/").build ();
    }

//    public Order createOrder(OrderDTO orderDTO) {
//        logger.info ("SRVICE Method:: executing createOrder:: {}", orderDTO.toString ());
//        webClient.post ()
//                .uri("/addProduct")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue (new Product(
//                        orderDTO.getId(),
//                        "Laptop",
//                        "Electronics",
//                        orderDTO.getQuantity(),
//                        123.45,
//                        new Suppliers ()
//                ))
//                .retrieve()
//                .bodyToMono(Product.class)
//                .block();
//Order
//        Order order = new Order();
//        return orderRepository.save(order);
//    }

    public String createOrder (OrderDTO orderDTO) {
        logger.info ("SERVICE Method:: executing createOrder:: {}", orderDTO.toString ());
        OrderEntity order = new OrderEntity ();
        order.setCustomerId (orderDTO.getCustomerId ());
        order.setStatus (OrderStatus.PENDING);
        order.setCurrency (orderDTO.getCurrency ());
        order.setSubtotalAmount (orderDTO.getSubtotalAmount ());
        order.setTaxAmount (orderDTO.getTaxAmount ());
        order.setTotalAmount (orderDTO.getTotalAmount ());
//                orderDTO.getVersion (),
        order.setCreatedAt (Instant.now ());
        order.setUpdatedAt (Instant.now());
        order.setOrderDetails (orderDTO.getOrderDetails ().stream ().map (orderDetailDTO -> {
            OrderDetailEntity orderDetailEntity = new OrderDetailEntity ();
            orderDetailEntity.setOrder (order);
            orderDetailEntity.setProductId (orderDetailDTO.getProductId ());
            orderDetailEntity.setQuantity (orderDetailDTO.getQuantity ());
            orderDetailEntity.setUnitPrice (orderDetailDTO.getUnitPrice ());
            orderDetailEntity.setLineTotal (orderDetailDTO.getLineTotal ());
            return orderDetailEntity;
        }).toList ());
        orderRepository.save (order);
//        return webClient.post()
//                .uri("/addProduct")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(new Product(
//                        orderDTO.getId(),
//                        "Laptop",
//                        "Electronics",
//                        orderDTO.getQuantity(),
//                        123.45,
//                        new Suppliers()
//                ))
//                .retrieve()
//                .bodyToMono(Product.class)
//                .flatMap(product -> {
//                    OrderEntity order = new OrderEntity ();
//                    // Set order properties based on product or orderDTO
//                    return Mono.just(orderRepository.save(order));
//                });
        return "Order Created.!";
    }

    @Transactional
    public List<OrderRecord> getAllOrders () {
        logger.info ("Fetching all orders from the database");
        return orderRepository.findAll ().stream ().map (this::mapToDto) // Accessing orderDetails here loads it while Session is open
                .toList ();
    }

    private OrderRecord mapToDto (OrderEntity orderEntity) {
        return OrderRecord.ofHeader (
                orderEntity.getOrderId (),
                orderEntity.getOrderId ().toString (),
                "abc@gmail.com",
                orderEntity.getStatus ().name (),
                orderEntity.getTotalAmount (),
                LocalDateTime.ofInstant (orderEntity.getCreatedAt (), ZoneOffset.UTC),
                orderEntity.getOrderDetails ().stream ()
                        .map (orderDetail -> OrderDetailRecord.ofHeader (
                                orderDetail.getOrderDetailId (),
                                orderDetail.getOrder ().getOrderId (),
                                orderDetail.getProductId (),
                                "Product Name",
                                orderDetail.getQuantity (),
                                orderDetail.getUnitPrice (),
                                orderDetail.getLineTotal ()
                        ))
                        .toList ()
        );
    }
}
