
package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import javafx.util.StringConverter;

import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class StaffViewController {

    @FXML
    private ComboBox<StaffAssignment> assignmentComboBox;

    @FXML
    private ComboBox<String> taskStatusComboBox;

    @FXML
    private TableView<StaffAssignment> assignedEventsTable;

    @FXML
    private TableColumn<StaffAssignment, Integer> colAssignmentId;

    @FXML
    private TableColumn<StaffAssignment, String> colAssignedEvent;

    @FXML
    private TableColumn<StaffAssignment, String> colAssignedTask;

    @FXML
    private TableColumn<StaffAssignment, String> colTaskStatus;

    @FXML
    private TableColumn<StaffAssignment, String> colAssignmentStatus;

    @FXML
    private TableView<EventSchedule> scheduleTable;

    @FXML
    private TableColumn<EventSchedule, String> colScheduleEvent;

    @FXML
    private TableColumn<EventSchedule, LocalDate> colScheduleDate;

    @FXML
    private TableColumn<EventSchedule, LocalTime> colScheduleStart;

    @FXML
    private TableColumn<EventSchedule, LocalTime> colScheduleEnd;

    @FXML
    private TextArea issueDescriptionArea;

    private Staff staff;

    private ObservableList<StaffAssignment> assignmentList =
            FXCollections.observableArrayList();

    private ObservableList<EventSchedule> scheduleList =
            FXCollections.observableArrayList();

    private ArrayList<IssueReport> issueReports =
            new ArrayList<>();

    private int nextIssueId = 1;

    @FXML
    public void initialize() {

        staff = AppData.getStaffById(101);

        assignmentList.setAll(staff.viewAssignedEvents());

        for (EventSchedule schedule : AppData.officer.getSchedules()) {
            for (StaffAssignment assignment : staff.viewAssignedEvents()) {
                if (schedule.getEvent() == assignment.getEvent()) {
                    scheduleList.add(schedule);
                    break;
                }
            }
        }


        assignmentComboBox.setItems(assignmentList);

        assignmentComboBox.setConverter(new StringConverter<StaffAssignment>() {
            @Override
            public String toString(StaffAssignment assignment) {
                if (assignment == null) {
                    return "";
                }
                return assignment.getEvent().getEventName();
            }

            @Override
            public StaffAssignment fromString(String string) {
                return null;
            }
        });

        taskStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Pending",
                        "In Progress",
                        "Completed"
                )
        );

        colAssignmentId.setCellValueFactory(
                new PropertyValueFactory<>("assignmentId"));

        colAssignedEvent.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getEvent().getEventName()));

        colAssignedTask.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getTask().getTaskName()));

        colTaskStatus.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getTask().getStatus()));

        colAssignmentStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colScheduleEvent.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getEvent().getEventName()));

        colScheduleDate.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        colScheduleStart.setCellValueFactory(
                new PropertyValueFactory<>("startTime"));

        colScheduleEnd.setCellValueFactory(
                new PropertyValueFactory<>("endTime"));

        assignedEventsTable.setItems(assignmentList);
        scheduleTable.setItems(scheduleList);

        if (!assignmentList.isEmpty()) {
            assignmentComboBox.getSelectionModel().selectFirst();
        }
    }

    private StaffAssignment getSelectedAssignment() {
        StaffAssignment assignment =
                assignmentComboBox.getValue();

        if (assignment == null) {
            showMessage("Please select an assignment.");
        }

        return assignment;
    }

    @FXML
    private void handleViewAssignedEvents() {
        assignmentList.setAll(staff.viewAssignedEvents());
        assignedEventsTable.refresh();
    }

    @FXML
    private void handleViewAssignmentHistory() {
        assignmentList.setAll(staff.viewAssignmentHistory());
        assignedEventsTable.refresh();
    }

    @FXML
    private void handleViewEventSchedule() {
        scheduleTable.setItems(scheduleList);
        scheduleTable.refresh();
    }

    @FXML
    private void handleAcceptAssignment() {
        StaffAssignment assignment = getSelectedAssignment();

        if (assignment == null) {
            return;
        }

        assignment.setStatus("Accepted");
        assignedEventsTable.refresh();

        showMessage("Assignment accepted successfully.");
    }

    @FXML
    private void handleDeclineAssignment() {
        StaffAssignment assignment = getSelectedAssignment();

        if (assignment == null) {
            return;
        }

        assignment.setStatus("Declined");
        assignedEventsTable.refresh();

        showMessage("Assignment declined.");
    }

    @FXML
    private void handleUpdateTaskStatus() {
        StaffAssignment assignment = getSelectedAssignment();

        if (assignment == null) {
            return;
        }

        String status = taskStatusComboBox.getValue();

        if (status == null) {
            showMessage("Please select a task status.");
            return;
        }

        staff.updateTaskStatus(assignment.getTask(), status);

        assignedEventsTable.refresh();

        showMessage("Task status updated successfully.");
    }

    @FXML
    private void handleConfirmTaskCompletion() {
        StaffAssignment assignment = getSelectedAssignment();

        if (assignment == null) {
            return;
        }

        staff.confirmTaskCompletion(assignment.getTask());

        assignedEventsTable.refresh();

        showMessage("Task completion confirmed.");
    }

    @FXML
    private void handleReportIssue() {
        StaffAssignment assignment = getSelectedAssignment();

        if (assignment == null) {
            return;
        }

        String description = issueDescriptionArea.getText().trim();

        if (description.isEmpty()) {
            showMessage("Please describe the event issue.");
            return;
        }

        IssueReport issue = new IssueReport(
                nextIssueId++,
                staff,
                assignment.getEvent(),
                description,
                "Pending",
                LocalDate.now()
        );

        staff.reportIssue(issue);
        issueReports.add(issue);

        issueDescriptionArea.clear();

        showMessage("Event issue reported successfully.");
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Staff Dashboard");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
