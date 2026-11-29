package model;

import java.time.LocalDate;

public class IssueReport {
    private int issueId;
    private Staff staff;
    private Event event;
    private String description;
    private String status;
    private LocalDate reportDate;

    public IssueReport(int issueId, Staff staff, Event event,
                       String description, String status,
                       LocalDate reportDate) {
        this.issueId = issueId;
        this.staff = staff;
        this.event = event;
        this.description = description;
        this.status = status;
        this.reportDate = reportDate;
    }

    public int getIssueId() {
        return issueId;
    }

    public Staff getStaff() {
        return staff;
    }

    public Event getEvent() {
        return event;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
