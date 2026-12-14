package com.viva.audit.context;

import java.time.Instant;

public record AuditEvent(String entityName, String entityId, String action,
                         Instant timestamp, String username) { }
