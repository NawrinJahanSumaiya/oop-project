package com.example.banijjomela1;
import com.example.banijjomela1.id2310153.service.DataStore;
import javafx.application.Application; import javafx.fxml.FXMLLoader; import javafx.scene.Scene; import javafx.stage.Stage;
public class BanijjoMelaApp extends Application {
 public static Stage stage;
 @Override public void start(Stage s) throws Exception { stage=s; DataStore.load(); show("Home.fxml"); s.setTitle("Banijjo Mela - Trade Fair System"); s.show(); }
 public static void show(String file) throws Exception { FXMLLoader loader=new FXMLLoader(BanijjoMelaApp.class.getResource("/com/example/banijjomela1/id2310153/view/" +file)); stage.setScene(new Scene(loader.load(),1050,720)); }
 @Override public void stop(){ DataStore.save(); }
}
