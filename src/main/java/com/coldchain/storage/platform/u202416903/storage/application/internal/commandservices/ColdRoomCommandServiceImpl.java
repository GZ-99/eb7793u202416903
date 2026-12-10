package com.coldchain.storage.platform.u202416903.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202416903.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202416903.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u202416903.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u202416903.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202416903.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {
    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomCommandServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    public void handle(SeedColdRoomsCommand command) {
        if (this.coldRoomRepository.count() == 0) {
            List<ColdRoom> rooms = List.of(
                    new ColdRoom("CC-420001", "LIM01",
                            new StorageCapacity(12000, "KG")),
                    new ColdRoom("CC-420002", "LIM02",
                            new StorageCapacity(85.5, "TON")),
                    new ColdRoom("CC-420003", "LIM03",
                            new StorageCapacity(0, "KG")),
                    new ColdRoom("CC-420004", "LIM04",
                            new StorageCapacity(6450.75, "KG"))
            );
            rooms.forEach(this.coldRoomRepository::save);
        }
    }
}
