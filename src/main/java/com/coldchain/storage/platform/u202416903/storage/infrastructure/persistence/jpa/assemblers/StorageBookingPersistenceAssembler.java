package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

public class StorageBookingPersistenceAssembler {
    public static StorageBooking toDomain(StorageBookingPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StorageBooking(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerCode(),
                new StorageCapacity(
                        entity.getRequestedCapacity().amount(),
                        entity.getRequestedCapacity().unit()
                ),
                entity.getBookingStatus(),
                entity.getRequestedAt()
        );
    }

    public static StorageBookingPersistenceEntity toEntity(StorageBooking storageBooking) {
        if (storageBooking == null) {
            return null;
        }
        return StorageBookingPersistenceEntity.builder()
                .roomId(storageBooking.getRoomId())
                .customerCode(storageBooking.getCustomerCode())
                .requestedCapacity(new StorageCapacity(
                        storageBooking.getRequestedCapacity().amount(),
                        storageBooking.getRequestedCapacity().unit()
                ))
                .bookingStatus(storageBooking.getBookingStatus())
                .requestedAt(storageBooking.getRequestedAt())
                .build();
    }
}
