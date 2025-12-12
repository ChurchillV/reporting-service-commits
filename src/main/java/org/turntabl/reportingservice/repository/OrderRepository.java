package org.turntabl.reportingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.turntabl.reportingservice.model.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

}
