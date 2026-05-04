-- V1_CREATE_TABLE_EVENT.SQL
CREATE TABLE Events (
    id BIGSERIAL PRIMARY KEY,
    name_event VARCHAR(255) NOT  NULL,
    description_event TEXT,
    identifier VARCHAR(255) NOT NULL UNIQUE,
    start_event TIMESTAMP NOT NULL,
    end_event TIMESTAMP NOT NULL,
    local_event VARCHAR(255) NOT NULL,
    capacity  INTEGER NOT NULL,
    organizer VARCHAR(255) NOT NULL,
    event_type VARCHAR(255) NOT NULL
);
