package com.coldchain.storage.platform.u202416903.storage.application.commands;

public record CreateStorageBookingCommand(
        Long roomId,
        String customerCode,
        double amount,
        String unit,
        String bookingStatus,
        String requestedAt
) {
    public CreateStorageBookingCommand {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("Room ID cannot be null or less than cero.");
        }
        if (customerCode == null || customerCode.isBlank()) {
            throw new IllegalArgumentException("Customer code cannot be null or blank.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount cannot be cero or less.");
        }
        if (unit == null || unit.isBlank()) {
            throw new IllegalArgumentException("Unit cannot be null or blank.");
        }
        if (bookingStatus == null || bookingStatus.isBlank()) {
            throw new IllegalArgumentException("Booking Status cannot be null or blank");
        }
        if (requestedAt == null || requestedAt.isBlank()) {
            throw new IllegalArgumentException("Request At cannot be null or blank");
        }
    }
}
