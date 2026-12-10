package com.coldchain.storage.platform.u202416903.storage.application.queryservices;

import com.coldchain.storage.platform.u202416903.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202416903.storage.application.queries.GetColdRoomByIdQuery;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomQueryService {
    List<ColdRoom> handle(GetAllColdRoomsQuery query);

    Optional<ColdRoom> handle(GetColdRoomByIdQuery query);
}
