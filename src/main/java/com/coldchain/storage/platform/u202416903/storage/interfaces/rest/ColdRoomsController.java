package com.coldchain.storage.platform.u202416903.storage.interfaces.rest;

import com.coldchain.storage.platform.u202416903.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u202416903.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202416903.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202416903.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202416903.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Cold Rooms", description = "Cold Room management endpoints")
public class ColdRoomsController {
    private final ColdRoomCommandService coldRoomCommandService;
    private final ColdRoomQueryService coldRoomQueryService;

    public ColdRoomsController(ColdRoomCommandService coldRoomCommandService, ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomCommandService = coldRoomCommandService;
        this.coldRoomQueryService = coldRoomQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all cold rooms", description = "Retrieves a list of all available cold rooms.")
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {
        var coldRooms = coldRoomQueryService.handle(new GetAllColdRoomsQuery());
        var coldRoomResources = coldRooms.stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(coldRoomResources);
    }
}
