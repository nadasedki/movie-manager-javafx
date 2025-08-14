package projetjava.netflix;

import entities.Episode;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class episodeController {
	 @FXML
	    private Label episodenum;

	    @FXML
	    private Label note;

	    @FXML
	    private Label votant;

	    @FXML
	    private Label vue;
	    @SuppressWarnings("exports")
		public void setData(Episode epi) {
	    	
	    	
	    	note.setText(Double.toString(epi.getNote()));
	    	vue.setText(Integer.toString(epi.getVue()));
	    	episodenum.setText(Integer.toString(epi.getNum()));
	    	votant.setText(Integer.toString(epi.getNbVotant()));
	    	
	    }
}
