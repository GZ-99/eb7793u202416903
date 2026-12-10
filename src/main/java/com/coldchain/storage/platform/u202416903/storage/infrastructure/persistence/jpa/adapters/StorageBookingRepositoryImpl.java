package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202416903.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202416903.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import org.springframework.stereotype.Repository;

@Repository
public class StorageBookingRepositoryImpl implements StorageBookingRepository {
    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingRepositoryImpl(StorageBookingPersistenceRepository storageBookingPersistenceRepository,
                                        DomainEventPublisher domainEventPublisher) {
        this.storageBookingPersistenceRepository = storageBookingPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        var saved = storageBookingPersistenceRepository.save(StorageBookingPersistenceAssembler.toEntity(storageBooking));
        var savedStorageBooking = StorageBookingPersistenceAssembler.toDomain(saved);
        domainEventPublisher.publishAndClearEvents(storageBooking);
        return savedStorageBooking;
    }
}
