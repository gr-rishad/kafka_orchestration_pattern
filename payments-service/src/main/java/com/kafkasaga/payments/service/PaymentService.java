package com.kafkasaga.payments.service;

import com.kafkasaga.core.dtos.Payment;

import java.util.List;

public interface PaymentService {

    List<Payment> findAll();
    Payment process(Payment payment);
}
