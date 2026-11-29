package controller;

import model.*;
import java.util.ArrayList;

public class EventMarketingOfficerController {

    private EventMarketingOfficer officer;

    public EventMarketingOfficerController(EventMarketingOfficer officer) {
        this.officer = officer;
    }

    public void createEvent(Event event) {
        officer.createEvent(event);
    }

    public void updateEvent(Event event) {
        officer.updateEvent(event);
    }

    public void scheduleEvent(EventSchedule schedule) {
        officer.scheduleEvent(schedule);
    }

    public void createCampaign(MarketingCampaign campaign) {
        officer.createCampaign(campaign);
    }

    public void updateCampaign(MarketingCampaign campaign) {
        officer.updateCampaign(campaign);
    }

    public void assignStaff(StaffAssignment assignment) {
        officer.assignStaff(assignment);
    }

    public void monitorEvent(Event event, String status) {
        officer.monitorEvent(event, status);
    }

    public void generateReport(EventReport report) {
        officer.generateReport(report);
    }

    public ArrayList<Event> getAllEvents() {
        return officer.getEvents();
    }

    public ArrayList<MarketingCampaign> getAllCampaigns() {
        return officer.getCampaigns();
    }
}