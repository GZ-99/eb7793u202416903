package com.coldchain.storage.platform.u202416903.storage.interfaces.rest;

import com.coldchain.storage.platform.u202416903.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202416903.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources.StorageBookingRequestResource;
import com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources.StorageBookingResponseResource;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/storage-bookings", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Storage Bookings", description = "Storage Booking management endpoints")
public class StorageBookingsController {
    private final StorageBookingCommandService storageBookingCommandService;

    public StorageBookingsController(StorageBookingCommandService storageBookingCommandService) {
        this.storageBookingCommandService = storageBookingCommandService;
    }

    @PostMapping
    public ResponseEntity<StorageBookingResponseResource> createStorageBooking
            (@Valid @RequestBody StorageBookingRequestResource resource) {
        var command = new CreateStorageBookingCommand(
                resource.roomId(),
                resource.customerCode(),
                resource.amount(),
                resource.unit(),
                resource.bookingStatus(),
                resource.requestedAt()
        );

        StorageBooking storageBooking = storageBookingCommandService.handle(command);

        var response = new StorageBookingResponseResource(
                storageBooking.getRoomId(),
                storageBooking.getCustomerCode(),
                storageBooking.getRequestedCapacity().amount(),
                storageBooking.getRequestedCapacity().unit(),
                storageBooking.getBookingStatus().toString(),
                storageBooking.getRequestedAt().toString()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
