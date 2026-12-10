package com.coldchain.storage.platform.u202416903.storage.application.queries;

public record GetColdRoomByIdQuery(Long coldRoomId) {
    public GetColdRoomByIdQuery {
        if (coldRoomId == null || coldRoomId <= 0)
            throw new IllegalArgumentException("Cold room id is required.");
    }
}
