package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "storage-bookings")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "customer_code", nullable = false)
    private String customerCode;

    @Embedded
    @Column(name = "requested_capacity", nullable = false)
    private StorageCapacity requestedCapacity;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
