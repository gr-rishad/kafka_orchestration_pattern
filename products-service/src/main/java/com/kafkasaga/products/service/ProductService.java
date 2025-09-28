package com.kafkasaga.products.service;

import com.kafkasaga.core.dtos.Product;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    Product save(Product product);

    List<Product> findAll();

    Product reserve(Product desiredProduct, UUID productId);

    void cancelReservation(Product productToCancel, UUID orderId);
}
