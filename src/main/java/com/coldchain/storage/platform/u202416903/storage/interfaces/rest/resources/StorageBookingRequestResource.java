package com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StorageBookingRequestResource(
        //@NotNull(message = "Room Identifier is required")
        Long roomId,

        //@NotNull(message = "Customer Code is required")
        //@NotBlank(message = "Customer Code is required")
        String customerCode,

        //@NotNull(message = "Amount is required")
        //@NotBlank(message = "Amount is required")
        double amount,

        //@NotNull(message = "Unit is required")
        //@NotBlank(message = "Unit is required")
        String unit,

        //@NotNull(message = "Booking Status is required")
        //@NotBlank(message = "Booking Status is required")
        String bookingStatus,

        //@NotNull(message = "Request At is required")
        //@NotBlank(message = "Request At is required")
        String requestedAt
) {
}
