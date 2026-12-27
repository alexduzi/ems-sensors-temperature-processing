package com.alexduzi.sensors.temperature.processing.common;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.UUID;

public class UUIDv7Utils {
    private UUIDv7Utils() {

    }

    public static OffsetDateTime extractOffsetDateTime(UUID uuid) {
        if (uuid == null) {
            return null;
        }
        long time = uuid.getMostSignificantBits() >>> 16; // remover o bit da versão

        return OffsetDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
    }
}
