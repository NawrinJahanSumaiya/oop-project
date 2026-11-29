package model;

public class EventReport {
    private int reportId;
    private Event event;
    private int totalRegistrations;
    private int totalAttendance;
    private String summary;

    public EventReport(int reportId, Event event,
                       int totalRegistrations,
                       int totalAttendance, String summary) {
        this.reportId = reportId;
        this.event = event;
        this.totalRegistrations = totalRegistrations;
        this.totalAttendance = totalAttendance;
        this.summary = summary;
    }

    public int getReportId() {
        return reportId;
    }

    public Event getEvent() {
        return event;
    }

    public int getTotalRegistrations() {
        return totalRegistrations;
    }

    public int getTotalAttendance() {
        return totalAttendance;
    }

    public String getSummary() {
        return summary;
    }
}
