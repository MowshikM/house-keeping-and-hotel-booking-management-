// src/main/java/com/examly/springapp/service/PaymentService.java
package com.examly.springapp.service;

import com.examly.springapp.model.Payment;
import java.util.List;

public interface PaymentService {
    Payment create(Payment payment);
    List<Payment> getAll();
    Payment update(Long id, Payment payment);
    void delete(Long id);
}
