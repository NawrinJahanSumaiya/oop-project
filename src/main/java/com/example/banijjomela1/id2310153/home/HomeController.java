package com.example.banijjomela1.id2310153.home;
import com.example.banijjomela1.BanijjoMelaApp; import javafx.fxml.FXML;
public class HomeController { @FXML public void openVisitor() throws Exception{BanijjoMelaApp.show("VisitorDashboard.fxml");} @FXML public void openOfficer() throws Exception{BanijjoMelaApp.show("TicketingOfficerDashboard.fxml");} }
