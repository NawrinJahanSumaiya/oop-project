package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class EventSchedule {
    private int scheduleId;
    private Event event;
    private Venue venue;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    public EventSchedule(int scheduleId, Event event, Venue venue,
                         LocalDate date, LocalTime startTime,
                         LocalTime endTime) {
        this.scheduleId = scheduleId;
        this.event = event;
        this.venue = venue;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public Event getEvent() {
        return event;
    }

    public Venue getVenue() {
        return venue;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
