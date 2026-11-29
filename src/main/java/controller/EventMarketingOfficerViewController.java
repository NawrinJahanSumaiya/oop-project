

package controller;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import javafx.util.StringConverter;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import model.AppData;

import model.Event;
import model.EventMarketingOfficer;
import model.EventSchedule;
import model.Venue;
import model.MarketingCampaign;
import model.Staff;
import model.StaffAssignment;
import model.Task;
import model.EventReport;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Optional;

public class EventMarketingOfficerViewController {

    @FXML private TextField eventNameField;
    @FXML private TextArea eventDescriptionArea;
    @FXML private TextField capacityField;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private DatePicker eventDatePicker;

    @FXML private TableView<Event> eventInfoTable;
    @FXML private TableColumn<Event, Integer> colEventId;
    @FXML private TableColumn<Event, String> colEventName;
    @FXML private TableColumn<Event, LocalDate> colDate;
    @FXML private TableColumn<Event, String> colVenue;
    @FXML private TableColumn<Event, String> colStatus;
    @FXML private TableColumn<Event, String> colCampaign;

    @FXML private ComboBox<Event> scheduleEventComboBox;
    @FXML private ComboBox<Venue> venueComboBox;
    @FXML private DatePicker scheduleDatePicker;
    @FXML private TextField startTimeField;
    @FXML private TextField endTimeField;

    @FXML private TextField campaignNameField;
    @FXML private TextArea campaignDescriptionArea;
    @FXML private ComboBox<String> platformComboBox;
    @FXML private DatePicker campaignStartDatePicker;
    @FXML private DatePicker campaignEndDatePicker;

    @FXML private ComboBox<Staff> staffIdComboBox;
    @FXML private ComboBox<Event> monitorEventIdComboBox;
    @FXML private TextField taskNameField;
    @FXML private TextField taskDescriptionField;
    @FXML private ComboBox<String> eventStatusComboBox;

    private EventMarketingOfficer officer = AppData.officer;

    private ArrayList<Staff> staffMembers = AppData.staffMembers;

    @FXML
    public void initialize() {

        categoryComboBox.setItems(FXCollections.observableArrayList(
                "Food", "Technology", "Cultural",
                "Business", "Education", "Other"
        ));

        platformComboBox.setItems(FXCollections.observableArrayList(
                "Facebook", "Instagram", "YouTube",
                "TikTok", "LinkedIn"
        ));

        eventStatusComboBox.setItems(FXCollections.observableArrayList(
                "Planned", "Ongoing", "Completed", "Cancelled"
        ));

        colEventId.setCellValueFactory(
                new PropertyValueFactory<>("eventId"));
        colEventName.setCellValueFactory(
                new PropertyValueFactory<>("eventName"));
        colDate.setCellValueFactory(
                new PropertyValueFactory<>("eventDate"));
        colVenue.setCellValueFactory(
                new PropertyValueFactory<>("venue"));
        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));
        colCampaign.setCellValueFactory(
                data -> new SimpleStringProperty("-"));

        scheduleEventComboBox.setConverter(new StringConverter<Event>() {
            @Override
            public String toString(Event event) {
                return event == null ? "" : event.getEventName();
            }

            @Override
            public Event fromString(String string) {
                return null;
            }
        });

        monitorEventIdComboBox.setConverter(new StringConverter<Event>() {
            @Override
            public String toString(Event event) {
                return event == null ? "" :
                        event.getEventId() + " - " + event.getEventName();
            }

            @Override
            public Event fromString(String string) {
                return null;
            }
        });

        venueComboBox.setConverter(new StringConverter<Venue>() {
            @Override
            public String toString(Venue venue) {
                return venue == null ? "" : venue.getVenueName();
            }

            @Override
            public Venue fromString(String string) {
                return null;
            }
        });

        venueComboBox.setItems(FXCollections.observableArrayList(
                new Venue(1, "Main Auditorium", "Main Campus", 500),
                new Venue(2, "Conference Hall", "Building A", 200),
                new Venue(3, "Open Ground", "Outdoor Area", 1000)
        ));



        staffIdComboBox.setItems(
                FXCollections.observableArrayList(staffMembers));

        staffIdComboBox.setConverter(new StringConverter<Staff>() {
            @Override
            public String toString(Staff staff) {
                return staff == null ? "" :
                        staff.getStaffId() + " - " + staff.getName();
            }

            @Override
            public Staff fromString(String string) {
                return null;
            }
        });

        refreshEventTable();
        refreshScheduleEventChoices();
        refreshMonitorEventChoices();

        eventInfoTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldEvent, selectedEvent) -> {
                    if (selectedEvent != null) {
                        eventNameField.setText(selectedEvent.getEventName());
                        eventDescriptionArea.setText(
                                selectedEvent.getDescription());
                        capacityField.setText(
                                String.valueOf(selectedEvent.getCapacity()));
                        categoryComboBox.setValue(
                                selectedEvent.getCategory());
                        eventDatePicker.setValue(
                                selectedEvent.getEventDate());
                    }
                });
    }

    @FXML
    private void handleCreateUpdateEvent() {

        try {
            String name = eventNameField.getText().trim();
            String description = eventDescriptionArea.getText().trim();
            String capacityText = capacityField.getText().trim();
            String category = categoryComboBox.getValue();
            LocalDate date = eventDatePicker.getValue();

            if (name.isEmpty() || capacityText.isEmpty()
                    || category == null || date == null) {
                showAlert("Please fill in all required event fields.");
                return;
            }

            int capacity = Integer.parseInt(capacityText);

            if (capacity <= 0) {
                showAlert("Capacity must be greater than zero.");
                return;
            }

            Event selectedEvent =
                    eventInfoTable.getSelectionModel().getSelectedItem();

            if (selectedEvent == null) {
                int newId = 1;

                for (Event event : officer.getEvents()) {
                    if (event.getEventId() >= newId) {
                        newId = event.getEventId() + 1;
                    }
                }

                Event newEvent = new Event(
                        newId, name, description, capacity,
                        category, "Planned", "Not assigned",
                        date, null, null
                );

                officer.createEvent(newEvent);
                showAlert("Event created successfully!");

            } else {
                selectedEvent.setEventName(name);
                selectedEvent.setDescription(description);
                selectedEvent.setCapacity(capacity);
                selectedEvent.setCategory(category);
                selectedEvent.setEventDate(date);

                showAlert("Event updated successfully!");
            }

            refreshEventTable();
            refreshScheduleEventChoices();
            refreshMonitorEventChoices();
            clearEventFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid number for capacity.");
        }
    }

    @FXML
    private void handleScheduleEvent() {

        Event selectedEvent = scheduleEventComboBox.getValue();
        Venue selectedVenue = venueComboBox.getValue();
        LocalDate date = scheduleDatePicker.getValue();

        String startText = startTimeField.getText().trim();
        String endText = endTimeField.getText().trim();

        if (selectedEvent == null || selectedVenue == null
                || date == null || startText.isEmpty()
                || endText.isEmpty()) {
            showAlert("Please fill in all scheduling fields.");
            return;
        }

        try {
            LocalTime startTime = LocalTime.parse(startText);
            LocalTime endTime = LocalTime.parse(endText);

            if (!endTime.isAfter(startTime)) {
                showAlert("End time must be later than start time.");
                return;
            }

            if (selectedVenue.getCapacity() < selectedEvent.getCapacity()) {
                showAlert("Venue capacity is too small for this event.");
                return;
            }

            int scheduleId = officer.getSchedules().size() + 1;

            EventSchedule schedule = new EventSchedule(
                    scheduleId, selectedEvent, selectedVenue,
                    date, startTime, endTime
            );

            officer.scheduleEvent(schedule);

            selectedEvent.setVenue(selectedVenue.getVenueName());
            selectedEvent.setEventDate(date);
            selectedEvent.setStartTime(startTime);
            selectedEvent.setEndTime(endTime);

            refreshEventTable();

            scheduleEventComboBox.setValue(null);
            venueComboBox.setValue(null);
            scheduleDatePicker.setValue(null);
            startTimeField.clear();
            endTimeField.clear();

            showAlert("Event scheduled successfully!");

        } catch (Exception e) {
            showAlert("Please enter time in HH:MM format, for example 09:30.");
        }
    }

    @FXML
    private void handleCreateCampaign() {

        String name = campaignNameField.getText().trim();
        String description = campaignDescriptionArea.getText().trim();
        String platform = platformComboBox.getValue();
        LocalDate startDate = campaignStartDatePicker.getValue();
        LocalDate endDate = campaignEndDatePicker.getValue();

        if (name.isEmpty() || description.isEmpty()
                || platform == null || startDate == null || endDate == null) {
            showAlert("Please fill in all campaign fields.");
            return;
        }

        if (endDate.isBefore(startDate)) {
            showAlert("End date cannot be before start date.");
            return;
        }

        MarketingCampaign existingCampaign = null;

        for (MarketingCampaign campaign : officer.getCampaigns()) {
            if (campaign.getCampaignName().equalsIgnoreCase(name)) {
                existingCampaign = campaign;
                break;
            }
        }

        if (existingCampaign != null) {
            existingCampaign.setDescription(description);
            existingCampaign.setPlatform(platform);
            existingCampaign.setStartDate(startDate);
            existingCampaign.setEndDate(endDate);

            showAlert("Marketing campaign updated successfully!");

        } else {
            int campaignId = officer.getCampaigns().size() + 1;

            MarketingCampaign campaign = new MarketingCampaign(
                    campaignId, name, description, platform,
                    startDate, endDate, "Planned"
            );

            officer.createCampaign(campaign);
            showAlert("Marketing campaign created successfully!");
        }

        campaignNameField.clear();
        campaignDescriptionArea.clear();
        platformComboBox.setValue(null);
        campaignStartDatePicker.setValue(null);
        campaignEndDatePicker.setValue(null);
    }

    @FXML
    private void handleAssignStaff() {

        Staff selectedStaff = staffIdComboBox.getValue();
        Event selectedEvent = monitorEventIdComboBox.getValue();
        String taskName = taskNameField.getText().trim();
        String taskDescription = taskDescriptionField.getText().trim();

        if (selectedStaff == null || selectedEvent == null
                || taskName.isEmpty() || taskDescription.isEmpty()) {
            showAlert("Please select staff and event and enter task details.");
            return;
        }

        int taskId = officer.getAssignments().size() + 1;
        int assignmentId = officer.getAssignments().size() + 1;

        Task task = new Task(
                taskId, taskName, taskDescription, "Assigned"
        );

        StaffAssignment assignment = new StaffAssignment(
                assignmentId, selectedStaff, selectedEvent,
                task, "Assigned"
        );

        officer.assignStaff(assignment);
        selectedStaff.addAssignment(assignment);

        taskNameField.clear();
        taskDescriptionField.clear();
        staffIdComboBox.setValue(null);

        showAlert("Staff assigned successfully!");
    }

    @FXML
    private void handleUpdateStatus() {

        Event selectedEvent = monitorEventIdComboBox.getValue();
        String status = eventStatusComboBox.getValue();

        if (selectedEvent == null || status == null) {
            showAlert("Please select an event and its new status.");
            return;
        }

        officer.monitorEvent(selectedEvent, status);

        refreshEventTable();

        showAlert("Event status updated successfully!");
    }

    @FXML
    private void handleGenerateReport() {

        Event selectedEvent = monitorEventIdComboBox.getValue();

        if (selectedEvent == null) {
            showAlert("Please select an event first.");
            return;
        }

        TextInputDialog registrationDialog = new TextInputDialog();
        registrationDialog.setTitle("Event Performance Report");
        registrationDialog.setHeaderText("Enter total registrations");
        registrationDialog.setContentText("Registrations:");

        Optional<String> registrationResult =
                registrationDialog.showAndWait();

        if (!registrationResult.isPresent()) {
            return;
        }

        TextInputDialog attendanceDialog = new TextInputDialog();
        attendanceDialog.setTitle("Event Performance Report");
        attendanceDialog.setHeaderText("Enter total attendance");
        attendanceDialog.setContentText("Attendance:");

        Optional<String> attendanceResult =
                attendanceDialog.showAndWait();

        if (!attendanceResult.isPresent()) {
            return;
        }

        TextInputDialog summaryDialog = new TextInputDialog();
        summaryDialog.setTitle("Event Performance Report");
        summaryDialog.setHeaderText("Enter report summary");
        summaryDialog.setContentText("Summary:");

        Optional<String> summaryResult = summaryDialog.showAndWait();

        if (!summaryResult.isPresent()
                || summaryResult.get().trim().isEmpty()) {
            showAlert("Please enter a report summary.");
            return;
        }

        try {
            int registrations = Integer.parseInt(registrationResult.get());
            int attendance = Integer.parseInt(attendanceResult.get());

            if (registrations < 0 || attendance < 0
                    || attendance > registrations) {
                showAlert("Enter valid numbers. Attendance cannot exceed registrations.");
                return;
            }

            int reportId = officer.getReports().size() + 1;

            EventReport report = new EventReport(
                    reportId,
                    selectedEvent,
                    registrations,
                    attendance,
                    summaryResult.get().trim()
            );

            officer.generateReport(report);

            showAlert("Event performance report generated successfully!\n\n"
                    + "Event: " + selectedEvent.getEventName()
                    + "\nRegistrations: " + registrations
                    + "\nAttendance: " + attendance
                    + "\nSummary: " + summaryResult.get());

        } catch (NumberFormatException e) {
            showAlert("Please enter valid whole numbers.");
        }
    }

    private void refreshScheduleEventChoices() {
        scheduleEventComboBox.setItems(
                FXCollections.observableArrayList(officer.getEvents()));
    }

    private void refreshMonitorEventChoices() {
        monitorEventIdComboBox.setItems(
                FXCollections.observableArrayList(officer.getEvents()));
    }

    private void refreshEventTable() {
        eventInfoTable.setItems(
                FXCollections.observableArrayList(officer.getEvents())
        );
        eventInfoTable.refresh();
    }

    private void clearEventFields() {
        eventNameField.clear();
        eventDescriptionArea.clear();
        capacityField.clear();
        categoryComboBox.setValue(null);
        eventDatePicker.setValue(null);
        eventInfoTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Banijjo Mela");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    private void handleOpenStaffDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/StaffView.fxml")
            );

            Stage stage = new Stage();
            stage.setTitle("Banijjo Mela - Staff Dashboard");
            stage.setScene(new Scene(loader.load()));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
