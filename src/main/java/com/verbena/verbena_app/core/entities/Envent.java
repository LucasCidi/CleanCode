package com.verbena.verbena_app.core.entities;

import java.time.LocalDateTime;

import ch.qos.logback.core.spi.ConfigurationEvent.EventType;

public record Envent(
        String name,
        String description,
        LocalDateTime start,
        LocalDateTime end,
        Long id,
        String local,
        int capacity,
        String organizer,
        EventType type) {
}
