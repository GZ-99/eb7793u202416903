package com.coldchain.storage.platform.u202416903.storage.domain.repositories;

import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomRepository {
    List<ColdRoom> findAll();
    ColdRoom save(ColdRoom coldRoom);
    long count();

    Optional<ColdRoom> findById(Long id);
}
