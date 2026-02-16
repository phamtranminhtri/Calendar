package com.example.calendar;

import java.time.LocalDate;

public class Event {
    private String event;
    private LocalDate date;

//    public Event(String event, LocalDate date) {
//        this.event = event;
//        this.date = date;
//    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
