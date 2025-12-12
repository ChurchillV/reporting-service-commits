package org.turntabl.reportingservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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

    private String actor;

    private String action;

    private String details;

    private LocalDateTime timestamp;
}
