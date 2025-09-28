package com.kafkasaga.orders.dto;

import com.kafkasaga.core.types.OrderStatus;

import java.util.UUID;

public class CreateOrderResponse {

    private UUID orderId;
    private UUID productId;
    private UUID customerId;
    private Integer productQuantity;
    private OrderStatus status;

    public CreateOrderResponse() {
    }

    public CreateOrderResponse(UUID orderId, UUID productId, UUID customerId, Integer productQuantity, OrderStatus status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.productQuantity = productQuantity;
        this.status = status;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public Integer getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(Integer productQuantity) {
        this.productQuantity = productQuantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
