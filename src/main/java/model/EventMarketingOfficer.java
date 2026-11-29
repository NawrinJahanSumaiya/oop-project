package model;

import java.util.ArrayList;

public class EventMarketingOfficer {

    private int officerId;
    private String name;

    private ArrayList<Event> events;
    private ArrayList<EventSchedule> schedules;
    private ArrayList<MarketingCampaign> campaigns;
    private ArrayList<StaffAssignment> assignments;
    private ArrayList<EventReport> reports;

    public EventMarketingOfficer(int officerId, String name) {
        this.officerId = officerId;
        this.name = name;

        events = new ArrayList<>();
        schedules = new ArrayList<>();
        campaigns = new ArrayList<>();
        assignments = new ArrayList<>();
        reports = new ArrayList<>();
    }

    public void createEvent(Event event) {
        events.add(event);
    }

    public void updateEvent(Event event) {
        if (!events.contains(event)) {
            events.add(event);
        }
    }

    public void scheduleEvent(EventSchedule schedule) {
        schedules.add(schedule);
    }

    public void createCampaign(MarketingCampaign campaign) {
        campaigns.add(campaign);
    }

    public void updateCampaign(MarketingCampaign campaign) {
        if (!campaigns.contains(campaign)) {
            campaigns.add(campaign);
        }
    }

    public void assignStaff(StaffAssignment assignment) {
        assignments.add(assignment);
    }

    public void monitorEvent(Event event, String status) {
        event.setStatus(status);
    }

    public void generateReport(EventReport report) {
        reports.add(report);
    }

    public int getOfficerId() {
        return officerId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    public ArrayList<EventSchedule> getSchedules() {
        return schedules;
    }

    public ArrayList<MarketingCampaign> getCampaigns() {
        return campaigns;
    }

    public ArrayList<StaffAssignment> getAssignments() {
        return assignments;
    }

    public ArrayList<EventReport> getReports() {
        return reports;
    }
}