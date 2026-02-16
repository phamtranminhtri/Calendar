package com.example.calendar;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class CalendarController {

    @GetMapping("/event/today")
    public List<String> today() {
        return List.of();
    }

    @PostMapping("/event")
    public Map<String, String> event(@RequestBody Event event) {
        return Map.of(
                "message", "The event has been added!",
                "event", event.getEvent(),
                "date", event.getDate().toString()
        );
    }
//    public String event(@RequestBody Event event) {
//        return ":D";
//    }

}
