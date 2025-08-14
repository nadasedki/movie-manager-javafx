package projetjava.netflix;

import entities.Saison;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
public class seasonController  {


    @FXML
    private Label epinum;

    @FXML
    private Label note;

    @FXML
    private Label seasonnum;

    @FXML
    private HBox seasons;

    @FXML
    private Label votant;
    @SuppressWarnings("exports")
	@FXML 
    public HBox idk;
    @SuppressWarnings("exports")
	public static Saison s=new Saison();;
    

    
    @SuppressWarnings("exports")
	public  void setData(Saison season1) {
    	
    	s=season1;
    	note.setText(Double.toString(season1.getNote()));
    	epinum.setText(Integer.toString(season1.getNbrEpisode()));
    	seasonnum.setText(Integer.toString(season1.getNum()));
    	votant.setText(Integer.toString(season1.getNbrVotant()));
    	
    	
    }



	

}
