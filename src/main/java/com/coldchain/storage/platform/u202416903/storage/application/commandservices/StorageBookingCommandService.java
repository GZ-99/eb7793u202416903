package com.coldchain.storage.platform.u202416903.storage.application.commandservices;

import com.coldchain.storage.platform.u202416903.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;

public interface StorageBookingCommandService {
    StorageBooking handle(CreateStorageBookingCommand command);
}
