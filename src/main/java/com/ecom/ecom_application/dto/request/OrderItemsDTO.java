package com.ecom.ecom_application.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderItemsDTO {

    private Long id;
    private Long productId;
    private Integer quantity;
    private BigDecimal totalPrice;
    private BigDecimal subTotal;
}
