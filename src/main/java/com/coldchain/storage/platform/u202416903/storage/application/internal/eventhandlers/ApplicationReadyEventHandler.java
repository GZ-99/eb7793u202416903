package com.coldchain.storage.platform.u202416903.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202416903.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u202416903.storage.application.commandservices.ColdRoomCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service("storageApplicationReadyEventHandler")
@Slf4j
public class ApplicationReadyEventHandler {
    private final ColdRoomCommandService coldRoomCommandService;

    public ApplicationReadyEventHandler(ColdRoomCommandService coldRoomCommandService) {
        this.coldRoomCommandService = coldRoomCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        var command = new SeedColdRoomsCommand();
        this.coldRoomCommandService.handle(command);
    }
}
