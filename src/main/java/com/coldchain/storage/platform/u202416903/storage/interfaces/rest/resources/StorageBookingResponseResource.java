package com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources;

public record StorageBookingResponseResource(
        Long roomId,
        String customerCode,
        double amount,
        String unit,
        String bookingStatus,
        String requestedAt
) {
}
