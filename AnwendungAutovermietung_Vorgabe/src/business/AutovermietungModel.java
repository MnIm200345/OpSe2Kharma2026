package business;

import fileCreatorsKharma.*;
import javafx.beans.InvalidationListener;
import ownUtil.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

public class AutovermietungModel implements Observable{
	private ArrayList<Auto> autos = new ArrayList<Auto>();

	private Vector<Observer> observers =  new Vector<Observer>();
	
	private static AutovermietungModel instance;
	
	private AutovermietungModel() {
	}
	
	
	public static AutovermietungModel getInstance() {
		if(instance == null) {
			instance = new AutovermietungModel();
		}
		
		return instance;
	}
	
	public ArrayList<Auto> getAuto() {
		return autos;
	}

	public void addAuto(Auto auto) {
		this.autos.add(auto);
		notifyObservers();
	}
	
	
	public void leseAusDatei(String typ) throws IOException{
		ReaderCreatorKharma readerCreatorKharma = null;
		if("csv".equals(typ)) {
			readerCreatorKharma = new ConcreteCsvCreator();
		}else {
			readerCreatorKharma = new ConcreteTxtCreator();
		}
		
		ReaderProductKharma reader = readerCreatorKharma.factorymethod();
		String[] zeile = reader.leseAusDatei();
		addAuto(new Auto(zeile[0], 
				zeile[1], 
				zeile[2], 
				Float.parseFloat(zeile[3]), 
				zeile[4].split("_")
				
				));
		
		reader.schliesseDatei();
		notifyObservers();
	}
	
	public void schreibeAutoInCsvDatei() throws IOException{
		
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("AutosAusgabe.csv", true));
			
			for(Auto auto: autos) {
				aus.write(auto.gibAutoZurueck(';'));
			}	
			aus.close();
   			
			notifyObservers();
	}


	@Override
	public void addObserver(Observer obs) {
		this.observers.addElement(obs);
	}


	@Override
	public void removeObserver(Observer obs) {
		this.observers.removeElement(obs);
	}


	@Override
	public void notifyObservers() {
		for(Observer obs  : observers) {
			obs.update();
		}
	}

	
}
