package com.coldchain.storage.platform.u202416903.storage.application.commandservices;

import com.coldchain.storage.platform.u202416903.storage.application.commands.SeedColdRoomsCommand;

public interface ColdRoomCommandService {
    void handle(SeedColdRoomsCommand command);
}
