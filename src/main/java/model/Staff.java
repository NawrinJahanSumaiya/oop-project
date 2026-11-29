package model;

import java.util.ArrayList;

public class Staff {
    private int staffId;
    private String name;
    private ArrayList<StaffAssignment> assignments;
    private ArrayList<IssueReport> issueReports;

    public Staff(int staffId, String name) {
        this.staffId = staffId;
        this.name = name;
        assignments = new ArrayList<>();
        issueReports = new ArrayList<>();
    }

    public ArrayList<StaffAssignment> viewAssignedEvents() {
        return assignments;
    }
    public void addAssignment(StaffAssignment assignment) {
        if (!assignments.contains(assignment)) {
            assignments.add(assignment);
        }
    }

    public ArrayList<EventSchedule> viewEventSchedule() {
        ArrayList<EventSchedule> schedules = new ArrayList<>();

        for (StaffAssignment assignment : assignments) {
            if ("Accepted".equals(assignment.getStatus())) {
                // Schedules can be connected to assignments later.
            }
        }

        return schedules;
    }

    public void acceptAssignment(StaffAssignment assignment) {
        assignment.setStatus("Accepted");
        assignments.add(assignment);
    }

    public void declineAssignment(StaffAssignment assignment) {
        assignment.setStatus("Declined");
        assignments.add(assignment);
    }

    public void updateTaskStatus(Task task, String status) {
        task.setStatus(status);
    }

    public void reportIssue(IssueReport issue) {
        issueReports.add(issue);
    }

    public void confirmTaskCompletion(Task task) {
        task.setStatus("Completed");
    }

    public ArrayList<StaffAssignment> viewAssignmentHistory() {
        return assignments;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<IssueReport> getIssueReports() {
        return issueReports;
    }

}
