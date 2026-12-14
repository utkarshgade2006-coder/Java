package com.viva.audit.context;

import jakarta.persistence.Id;
import java.lang.reflect.Field;

final class EntityIdReader {
    private EntityIdReader() { }

    static String read(Object entity) {
        Class<?> type = entity.getClass();
        while (type != null && type != Object.class) {
            for (Field field : type.getDeclaredFields()) {
                if (field.isAnnotationPresent(Id.class)) {
                    try {
                        field.setAccessible(true);
                        Object value = field.get(entity);
                        return value == null ? "UNASSIGNED" : value.toString();
                    } catch (ReflectiveOperationException ex) {
                        throw new IllegalStateException("Cannot read entity ID", ex);
                    }
                }
            }
            type = type.getSuperclass();
        }
        return "UNKNOWN";
    }
}
