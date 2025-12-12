package org.turntabl.reportingservice.service;

import org.springframework.stereotype.Service;
import org.turntabl.reportingservice.model.Order;
import org.turntabl.reportingservice.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order) {
        order.setId(UUID.randomUUID());
        order.setCreatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrder(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(UUID id, Order update) {
        Order existing = getOrder(id);

        existing.setProduct(update.getProduct());
        existing.setSide(update.getSide());
        existing.setType(update.getType());
        existing.setQuantity(update.getQuantity());
        existing.setPrice(update.getPrice());
        existing.setStatus(update.getStatus());

        return orderRepository.save(existing);
    }

    public void deleteOrder(UUID id) {
        orderRepository.deleteById(id);
    }
}

