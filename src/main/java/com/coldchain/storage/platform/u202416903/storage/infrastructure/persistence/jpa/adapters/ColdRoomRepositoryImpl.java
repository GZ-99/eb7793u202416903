package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202416903.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202416903.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {
    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository coldRoomPersistenceRepository, DomainEventPublisher domainEventPublisher) {
        this.coldRoomPersistenceRepository = coldRoomPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream().map(ColdRoomPersistenceAssembler::toDomain).toList();
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var saved = coldRoomPersistenceRepository.save(ColdRoomPersistenceAssembler.toEntity(coldRoom));
        var savedColdRoom = ColdRoomPersistenceAssembler.toDomain(saved);
        domainEventPublisher.publishAndClearEvents(coldRoom);
        return savedColdRoom;
    }

    @Override
    public long count() {
        return this.coldRoomPersistenceRepository.count();
    }

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return coldRoomPersistenceRepository.findById(id).map(ColdRoomPersistenceAssembler::toDomain);
    }
}
