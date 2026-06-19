package com.helix.persistence.mapper;

import com.helix.domain.Status;
import org.mapstruct.Named;

public interface StatusMapper {

    @Named("stringToStatus")
    public static Status stringToStatus(String status) {
        if (status == null) {
            return null;
        }
        if (status.equals("IN PROGRESS")) {
            return Status.IN_PROGRESS;
        }

        return Status.valueOf(status.toUpperCase());
    }

    @Named("statusToString")
    public static String statusToString(Status status) {
        if (status == null) return null;

        if (status.equals(Status.IN_PROGRESS)) {
            return "IN PROGRESS";
        }

        return status.toString();
    }
}
