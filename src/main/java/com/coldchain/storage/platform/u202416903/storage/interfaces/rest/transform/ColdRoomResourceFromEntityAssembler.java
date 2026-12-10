package com.coldchain.storage.platform.u202416903.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources.ColdRoomResource;

public class ColdRoomResourceFromEntityAssembler {
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(entity.getId(), entity.getRoomCode(), entity.getLocationCode(),
                entity.getAvailableCapacity().amount(), entity.getAvailableCapacity().unit(),
                entity.roomStatus(entity.getAvailableCapacity().amount()));
    }
}
