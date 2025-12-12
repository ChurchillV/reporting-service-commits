package org.turntabl.reportingservice.service;

import org.springframework.stereotype.Service;
import org.turntabl.reportingservice.repository.OrderEventRepository;

@Service
public class OrderEventService {
    private final OrderEventRepository orderEventRepository;

    public OrderEventService(OrderEventRepository orderEventRepository) {
        this.orderEventRepository = orderEventRepository;
    }


}
