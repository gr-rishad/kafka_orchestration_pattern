package com.kafkasaga.orders.service;

import com.kafkasaga.core.types.OrderStatus;
import com.kafkasaga.orders.dto.OrderHistory;

import java.util.List;
import java.util.UUID;

public interface OrderHistoryService {

    void add(UUID orderId, OrderStatus orderStatus);

    List<OrderHistory> findByOrderId(UUID orderId);
}
