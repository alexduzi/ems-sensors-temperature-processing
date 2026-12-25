package com.alexduzi.sensors.temperature.processing;

import com.fasterxml.uuid.Generators;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.UUID;

public class UUIDv7Test {
    @Test
    void shouldGenerateUUIDv7() {
        UUID uuid1 = IdGenerator.generateTimeBasedUUID();
        UUID uuid2 = IdGenerator.generateTimeBasedUUID();
        UUID uuid3 = IdGenerator.generateTimeBasedUUID();
        UUID uuid4 = IdGenerator.generateTimeBasedUUID();

        OffsetDateTime uuidDatetime = UUIDv7Utils.extractOffsetDateTime(uuid1);
        System.out.println(uuidDatetime);
        System.out.println(uuid2);
        System.out.println(uuid3);
        System.out.println(uuid4);
    }
}
