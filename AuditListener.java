package com.viva.audit.listener;

import com.viva.audit.context.AuditEventQueue;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;

/** Reusable JPA entity listener. It does not call EntityManager inside callbacks. */
public class AuditListener {
    @PrePersist
    public void beforeInsert(Object entity) {
        AuditEventQueue.add(entity, "INSERT");
    }

    @PreUpdate
    public void beforeUpdate(Object entity) {
        AuditEventQueue.add(entity, "UPDATE");
    }

    @PreRemove
    public void beforeDelete(Object entity) {
        AuditEventQueue.add(entity, "DELETE");
    }
}
