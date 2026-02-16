package com.example.calendar;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
public class CalendarController {

    private final EventRepository repository;

    public CalendarController(EventRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/event/today")
    public List<Event> today() {
        LocalDate today = LocalDate.now();
        List<Event> events = repository.findAll();
        List<Event> todayEvents = new ArrayList<>();
        for (Event event : events) {
            if (event.getDate().equals(today)) {
                todayEvents.add(event);
            }
        }
        return todayEvents;
    }

    @PostMapping("/event")
    public Map<String, String> postEvent(@RequestBody @Valid Event event) {
        repository.save(event);
        return Map.of(
                "message", "The event has been added!",
                "event", event.getEvent(),
                "date", event.getDate().toString()
        );
    }

    @GetMapping("/event")
    public ResponseEntity<List<Event>> getEvent() {
        List<Event> events = repository.findAll();
        if (events.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(events);
    }

}
