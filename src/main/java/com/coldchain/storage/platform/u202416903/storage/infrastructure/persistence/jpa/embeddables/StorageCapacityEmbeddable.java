package com.coldchain.storage.platform.u202416903.storage.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class StorageCapacityEmbeddable {
    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "unit", nullable = false)
    private String unit;
}
