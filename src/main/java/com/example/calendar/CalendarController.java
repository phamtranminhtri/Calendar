package com.example.calendar;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CalendarController {

    @GetMapping("/event/today")
    public List<String> today() {
        return List.of();
    }

}
