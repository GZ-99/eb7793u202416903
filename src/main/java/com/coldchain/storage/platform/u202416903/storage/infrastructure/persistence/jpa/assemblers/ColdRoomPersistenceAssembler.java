package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public class ColdRoomPersistenceAssembler {
    public static ColdRoom toDomain(ColdRoomPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return new ColdRoom(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                new StorageCapacity(
                        entity.getAvailableCapacity().amount(),
                        entity.getAvailableCapacity().unit()
                )
        );
    }

    public static ColdRoomPersistenceEntity toEntity(ColdRoom coldRoom) {
        if (coldRoom == null) {
            return null;
        }
        return ColdRoomPersistenceEntity.builder()
                .roomCode(coldRoom.getRoomCode())
                .locationCode(coldRoom.getLocationCode())
                .availableCapacity(new StorageCapacity(
                        coldRoom.getAvailableCapacity().amount(),
                        coldRoom.getAvailableCapacity().unit()
                ))
                .build();
    }
}
