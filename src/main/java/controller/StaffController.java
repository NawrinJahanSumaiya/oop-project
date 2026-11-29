package controller;

import model.*;
import java.util.ArrayList;

public class StaffController {

    private Staff staff;

    public StaffController(Staff staff) {
        this.staff = staff;
    }

    // 1. View assigned events
    public ArrayList<StaffAssignment> viewAssignedEvents() {
        return staff.viewAssignedEvents();
    }

    // 2. View event schedule
    public ArrayList<EventSchedule> viewEventSchedule() {
        return staff.viewEventSchedule();
    }

    // 3. Accept assignment
    public void acceptAssignment(StaffAssignment assignment) {
        staff.acceptAssignment(assignment);
    }

    // 4. Decline assignment
    public void declineAssignment(StaffAssignment assignment) {
        staff.declineAssignment(assignment);
    }

    // 5. Update task status
    public void updateTaskStatus(Task task, String status) {
        staff.updateTaskStatus(task, status);
    }

    // 6. Report event issue
    public void reportIssue(IssueReport issue) {
        staff.reportIssue(issue);
    }

    // 7. Confirm task completion
    public void confirmTaskCompletion(Task task) {
        staff.confirmTaskCompletion(task);
    }

    // 8. View assignment history
    public ArrayList<StaffAssignment> viewAssignmentHistory() {
        return staff.viewAssignmentHistory();
    }
}