package com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects;

import java.util.Arrays;

public enum BookingStatus {
    PENDING(1),
    COMPLETED(2),
    CANCELLED(3),
    REJECTED(4);

    private final Integer id;

    BookingStatus(Integer id) { this.id = id; }

    public static BookingStatus fromString(String status) {
        return  Arrays.stream(BookingStatus.values())
                .filter(s -> s.name().equalsIgnoreCase(status))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("[BookingStatus] Invalid string for BookingStatus: " + status));
    }
}
