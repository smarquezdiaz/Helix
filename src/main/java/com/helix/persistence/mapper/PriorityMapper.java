package com.helix.persistence.mapper;

import com.helix.domain.Priority;
import org.mapstruct.Named;

public interface PriorityMapper {

    @Named("stringToPriority")
    public static Priority stringToPriority(String priority) {
        if (priority == null) {
            return null;
        }

        return Priority.valueOf(priority.toUpperCase());
    }

    @Named("priorityToString")
    public static String priorityToString(Priority priority) {
        if (priority == null) return null;

        return priority.toString();
    }
}
