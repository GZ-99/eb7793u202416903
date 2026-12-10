package com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202416903.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.RoomStatus;

public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {
    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;

    private Long activeBookingId;

    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity) {
        this.id = id;
        if (roomCode == null || !roomCode.matches("CC-\\d{6}")) {
            throw new IllegalArgumentException(
                    "Room code must have the format CC-123456"
            );
        }
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
    }

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
        this(null, roomCode, locationCode, availableCapacity);
    }

    public Long getId() {
        return id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public StorageCapacity getAvailableCapacity() {
        return availableCapacity;
    }

    public Long getActiveBookingId() {
        return activeBookingId;
    }

    public RoomStatus roomStatus(double amount) {
        amount = availableCapacity.amount();

        boolean rs = !(amount < 0);

        return rs ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE;
    }
}
