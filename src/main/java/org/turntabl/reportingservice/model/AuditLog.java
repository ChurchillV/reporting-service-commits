package org.turntabl.reportingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "audit_log")
@Builder
public class AuditLog {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name="actor")
    private String actor;

    @Column(name="action")
    private String action;

    @Column(name="details")
    private String details;

    @Column(name="created_at")
    private LocalDateTime createDev;
}
