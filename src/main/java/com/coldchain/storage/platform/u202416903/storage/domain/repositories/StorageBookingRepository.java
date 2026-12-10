package com.coldchain.storage.platform.u202416903.storage.domain.repositories;

import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;

public interface StorageBookingRepository {
    StorageBooking save(StorageBooking storageBooking);
}
