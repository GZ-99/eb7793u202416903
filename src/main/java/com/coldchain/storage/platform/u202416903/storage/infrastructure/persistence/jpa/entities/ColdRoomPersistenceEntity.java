package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cold-rooms")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(name = "room_code", nullable = false)
    private String roomCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    @Column(name = "available_capacity", nullable = false)
    private StorageCapacity availableCapacity;
}
