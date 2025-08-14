package projetjava.netflix;

import entities.Notification;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class NotifcardController {
	@FXML
    private Label date;

    

    @FXML
    private Label num;



    @FXML
    private Label numsa;

    @FXML
    private Label show;

    public void setData(Notification n) {
    	
   	 
    	show.setText(n.getNomSerie());
    	numsa.setText(String.valueOf(n.getNumSaison()));
    	num.setText(String.valueOf(n.getNumepi()));
    	
    	
    	
      
       
    	
    }
}
