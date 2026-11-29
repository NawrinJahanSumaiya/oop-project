package com.example.banijjomela1.id2310153.visitor.model;
import java.io.Serializable; import java.time.LocalDate; import java.time.LocalTime;
public class Event implements Serializable {private static final long serialVersionUID=1L; private String eventID,eventName,venue,description; private LocalDate eventDate; private LocalTime eventTime;
 public Event(String id,String n,LocalDate d,LocalTime t,String v,String desc){eventID=id;eventName=n;eventDate=d;eventTime=t;venue=v;description=desc;}
 public String getEventID(){return eventID;} public String getEventName(){return eventName;} public LocalDate getEventDate(){return eventDate;} public LocalTime getEventTime(){return eventTime;} public String getVenue(){return venue;} public String getDescription(){return description;}
 @Override public String toString(){return eventDate+" "+eventTime+" | "+eventName+" | "+venue+" | "+description;} }
