package projetjava.netflix;

import java.io.IOException;

import entities.Episode;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import service.EpisodeService;

public class episodeUserController {
	   

	    @FXML
	    private Label note;

	    @FXML
	    private Label num;
	    @SuppressWarnings("exports")
		public static Episode ep;
	    private Episode epi;

	    @FXML
	    void comment(ActionEvent event) throws IOException {
	    	ep=epi;
	    	App.setRoot("Comments");
	    	CommentsController.Episode=true;

	    }

	    @FXML
	    void review(ActionEvent event) throws IOException {
	    	ep=epi;
	    	App.setRoot("Review");
	    	ReviewController.Episode=true;

	    }

	    @FXML
	    void watch(ActionEvent event) {
	    	ep=epi;
	    	EpisodeService.AddVue(ep);

	    }
	    @SuppressWarnings("exports")
		public void setData(Episode e) {
	    	epi=e;
	    	num.setText(Integer.toString(e.getNum()));
	    	note.setText(Double.toString(e.getNote()));
	    	
	    }

}
