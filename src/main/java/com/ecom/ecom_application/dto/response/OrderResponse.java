package com.ecom.ecom_application.dto.response;

import com.ecom.ecom_application.dto.request.OrderItemsDTO;
import com.ecom.ecom_application.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {

    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemsDTO> items;
    private LocalDateTime createdAt;
}
