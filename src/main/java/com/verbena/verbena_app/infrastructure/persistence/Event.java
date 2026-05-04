package com.verbena.verbena_app.infrastructure.persistence;

import java.time.LocalDateTime;

import ch.qos.logback.core.spi.ConfigurationEvent.EventType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Events")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String name;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private Long id;
    private String local;
    private int capacity;
    private String organizer;
    @Enumerated(EnumType.STRING)
    private EventType type;
}
