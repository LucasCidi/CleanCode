package com.verbena.verbena_app.infrastructure.presentation;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.verbena.verbena_app.infrastructure.persistence.Event;

@RestController
@RequestMapping("api/v1")
public class EventController {
    
    @PostMapping("createEvent")
    public String createEvent(@RequestBody Event event) {
        return "Evento criado";
    }
}
