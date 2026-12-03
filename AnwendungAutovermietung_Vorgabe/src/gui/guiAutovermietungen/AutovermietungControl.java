package gui.guiAutovermietungen;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.*;
import javafx.stage.Stage;
import ownUtil.*;

public class AutovermietungControl implements Observer{
	private AutovermietungModel autovermietungModel;
	private AutovermietungView autovermietungView;
	
	public AutovermietungControl(Stage primaryStage){
		this.autovermietungModel = AutovermietungModel.getInstance();
		this.autovermietungView = new AutovermietungView(this, primaryStage, autovermietungModel);
		
		this.autovermietungModel.addObserver(this);
	}
	
	public void nehmeAutoAuf(){
    	try{ 
    		autovermietungModel.setAuto(new Auto(
    			autovermietungView.getTxtKennzeichen().getText(), 
   	            autovermietungView.getTxtTyp().getText(),
   	            autovermietungView.getTxtModell().getText(),
   	            Float.parseFloat(autovermietungView.getTxtTagespreis().getText()),
    		    autovermietungView.getTxtVermietetVonBis().getText().split(";")));
       	}
       	catch(Exception exc){
       		autovermietungView.zeigeFehlermeldungsfensterAn(exc.getMessage());
     	}
    }
	
	public void leseAusDatei(String typ){
    	try {
    		autovermietungModel.leseAusDatei(typ);
		}
		catch(IOException exc){
			autovermietungView.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
		catch(Exception exc){
			autovermietungView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}
	
	public void schreibeAutoInCsvDatei() {
		try {
			autovermietungModel.schreibeAutoInCsvDatei();
		}	
		catch(IOException exc){
			autovermietungView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			autovermietungView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		this.autovermietungView.zeigeAutosAn();
	}
	
}
