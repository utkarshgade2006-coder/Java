package com.viva.audit.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(name = "entity_name", nullable = false)
    private String entityName;

    @Column(name = "entity_id", nullable = false)
    private String entityId;

    @Column(nullable = false, length = 20)
    private String action;

    @Column(nullable = false)
    private Instant timestamp;

    @Column(name = "username", nullable = false)
    private String user;

    protected AuditLog() { }

    public AuditLog(String entityName, String entityId, String action, Instant timestamp, String user) {
        this.entityName = entityName;
        this.entityId = entityId;
        this.action = action;
        this.timestamp = timestamp;
        this.user = user;
    }

    public String getEntityName() { return entityName; }
    public String getEntityId() { return entityId; }
    public String getAction() { return action; }
    public Instant getTimestamp() { return timestamp; }
    public String getUser() { return user; }

    @Override
    public String toString() {
        return timestamp + " | " + action + " | " + entityName + "[" + entityId + "] | user=" + user;
    }
}
