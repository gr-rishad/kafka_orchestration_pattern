package com.kafkasaga.orders.service;

import com.kafkasaga.core.dtos.Order;

import java.util.UUID;

public interface OrderService {

    Order placeOrder(Order order);

    void approveOrder(UUID orderId);

}
