package com.kafkasaga.orders.repository;

import com.kafkasaga.orders.dto.OrderHistory;
import com.kafkasaga.orders.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {
}
