package com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects;

public record StorageCapacity(double amount, String unit) {
    public StorageCapacity {
        if (amount < 0) {
            throw new IllegalArgumentException("Storage capacity amount cannot be negative");
        }
        if (unit == null || unit.isBlank()) {
            throw new IllegalArgumentException("Storage capacity unit cannot be null or blank");
        }
    }
}
