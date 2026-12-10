package com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202416903.storage.domain.model.valueobjects.RoomStatus;
import io.swagger.v3.oas.annotations.media.Schema;

public record ColdRoomResource(
        @Schema(description = "Cold Room unique identifier", example = "1")
        Long id,

        @Schema(description = "Room Code", example = "CC-420001")
        String roomCode,

        @Schema(description = "Location Code", example = "LIM01")
        String locationCode,

        @Schema(description = "Amount", example = "12000.0")
        double amount,

        @Schema(description = "Unit", example = "KG")
        String unit,

        RoomStatus roomStatus
) {
}
