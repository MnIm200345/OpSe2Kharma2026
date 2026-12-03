package gui.guiFahrzeuguebersicht;
import business.*;
import javafx.stage.Stage;
import ownUtil.Observer;
public class FahrzeuguebersichtControl implements Observer {	
	private Fahrzeuguebersichtview fahrzeuguebersichtView;
	private AutovermietungModel autosModel;
	public FahrzeuguebersichtControl(Stage primaryStage){
 		this.autosModel = AutovermietungModel.getInstance(); 		
		this.fahrzeuguebersichtView = new Fahrzeuguebersichtview(this, primaryStage,autosModel);
		this.autosModel.addObserver(this);
	}
	@Override
	public void update() {
		// TODO Auto-generated method stub
		this.fahrzeuguebersichtView.zeigeAutosAn();
	}
}
