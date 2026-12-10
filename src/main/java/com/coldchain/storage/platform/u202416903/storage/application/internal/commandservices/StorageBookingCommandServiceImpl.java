package com.coldchain.storage.platform.u202416903.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202416903.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202416903.storage.domain.repositories.StorageBookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {
    private final StorageBookingRepository storageBookingRepository;

    public StorageBookingCommandServiceImpl(StorageBookingRepository storageBookingRepository) {
        this.storageBookingRepository = storageBookingRepository;
    }

    @Override
    public StorageBooking handle(CreateStorageBookingCommand command) {
        StorageBooking storageBooking = new StorageBooking(
                command.roomId(),
                command.customerCode(),
                new StorageCapacity(
                        command.amount(),
                        command.unit()),
                BookingStatus.fromString(command.bookingStatus()),
                LocalDateTime.parse(command.requestedAt())
        );
        return storageBookingRepository.save(storageBooking);
    }
}
