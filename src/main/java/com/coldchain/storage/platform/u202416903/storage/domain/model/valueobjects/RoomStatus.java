package com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects;

import java.util.Arrays;

public enum RoomStatus {
    AVAILABLE(1),
    UNAVAILABLE(2);

    private final Integer id;

    RoomStatus(Integer id) { this.id = id; }

    public static RoomStatus fromString(String status) {
        return  Arrays.stream(RoomStatus.values())
                .filter(s -> s.name().equalsIgnoreCase(status))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("[RoomStatus] Invalid string for RoomStatus: " + status));
    }
}
