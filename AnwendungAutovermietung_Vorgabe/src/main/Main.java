package main;

import gui.AutovermietungAnwendungssystem;
import gui.guiAutovermietungen.AutovermietungControl;
import gui.guiFahrzeuguebersicht.FahrzeuguebersichtControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new AutovermietungControl(primaryStage);
		
		Stage fensterFahrzeugueberischt = new Stage();
		new FahrzeuguebersichtControl(fensterFahrzeugueberischt);
		
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
