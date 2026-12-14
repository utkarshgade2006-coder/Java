package com.viva.audit.context;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** Lifecycle callbacks enqueue data only; persistence is performed by the service after callbacks return. */
public final class AuditEventQueue {
    private static final ThreadLocal<List<AuditEvent>> EVENTS =
            ThreadLocal.withInitial(ArrayList::new);
    private AuditEventQueue() { }

    public static void add(Object entity, String action) {
        String entityId = EntityIdReader.read(entity);
        EVENTS.get().add(new AuditEvent(entity.getClass().getSimpleName(), entityId,
                action, Instant.now(), UserContext.getCurrentUser()));
    }

    public static List<AuditEvent> drain() {
        List<AuditEvent> copy = new ArrayList<>(EVENTS.get());
        EVENTS.get().clear();
        return copy;
    }

    public static void clear() {
        EVENTS.remove();
    }
}
