// src/main/java/com/examly/springapp/service/PaymentServiceImpl.java
package com.examly.springapp.service;

import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepo repo;

    public PaymentServiceImpl(PaymentRepo repo) {
        this.repo = repo;
    }

    @Override
    public Payment create(Payment payment) {
        return repo.save(payment);
    }

    @Override
    public List<Payment> getAll() {
        return repo.findAll();
    }

    @Override
    public Payment update(Long id, Payment payment) {
        payment.setId(id);
        return repo.save(payment);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
