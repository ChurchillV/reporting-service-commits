package org.turntabl.reportingservice.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "order")
@Builder
public class Order {
    @Id
    private UUID id;

    @Column(name="product", nullable = false)
    private String product;

    @Column(name="side", nullable = false)
    private String side;

    @Column(name="type", nullable = false)
    private String type;

    @Column(name="quantity", nullable = false)
    private long quantity;

    @Column(name="price", nullable =false)
    private BigDecimal price;

    @Column(name="status", nullable = false)
    private String status;

    @Column(name="created_at")
    private LocalDateTime createdAt;
}
