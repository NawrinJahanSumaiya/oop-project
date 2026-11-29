package model;

public class StaffAssignment {
    private int assignmentId;
    private Staff staff;
    private Event event;
    private Task task;
    private String status;

    public StaffAssignment(int assignmentId, Staff staff,
                           Event event, Task task, String status) {
        this.assignmentId = assignmentId;
        this.staff = staff;
        this.event = event;
        this.task = task;
        this.status = status;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public Staff getStaff() {
        return staff;
    }

    public Event getEvent() {
        return event;
    }

    public Task getTask() {
        return task;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}



