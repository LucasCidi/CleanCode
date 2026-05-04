package com.verbena.verbena_app.core.usecases;

import io.micrometer.observation.Observation.Event;

public interface CreateEventCase {
    
    public Event execute(Event event);

}
