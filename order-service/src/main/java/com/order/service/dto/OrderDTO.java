package com.order.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ms.entities.service.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class OrderDTO {

    private Long customerId;

    private OrderStatus status;

    private String currency;

    private BigDecimal subtotalAmount;

    private BigDecimal taxAmount;

    private BigDecimal totalAmount;

    @JsonProperty("orderDetails")
    private List<OrderDetailDTO> orderDetails;

}
