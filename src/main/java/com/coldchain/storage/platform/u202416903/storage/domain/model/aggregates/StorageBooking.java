package com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202416903.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;

public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {
    private Long id;
    private Long roomId;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

    public StorageBooking(Long id, Long roomId, String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus,
                          LocalDateTime requestedAt) {
        this.id = id;
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = bookingStatus;
        this.requestedAt = requestedAt;
    }

    public StorageBooking(Long roomId, String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus,
                          LocalDateTime requestedAt) {
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.requestedAt = requestedAt;
        this.bookingStatus = bookingStatus;
    }

    public Long getId() {
        return id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public StorageCapacity getRequestedCapacity() {
        return requestedCapacity;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }
}
