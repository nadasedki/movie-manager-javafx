package projetjava.netflix;

import java.io.IOException;

import entities.Saison;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class SeasonUserController {
	@FXML
    private Label epinum;

    @FXML HBox idk;

    @FXML
    private Label note;

    @FXML
    private Label seasonnum;

    @FXML
    private HBox seasons;
    private Saison saison;

    @FXML
    void comment(ActionEvent event) throws IOException {
    	s=saison;
    	App.setRoot("Comments");
    	CommentsController.Saison=true;

    }

    @FXML
    void review(ActionEvent event) throws IOException {

s=saison;
App.setRoot("Review");
ReviewController.Saison=true;
    }
 @SuppressWarnings("exports")
public static Saison s=new Saison();;
    

    
    @SuppressWarnings("exports")
	public  void setData(Saison season1) {
    	
    	s=saison;
    	note.setText(Double.toString(season1.getNote()));
    	epinum.setText(Integer.toString(season1.getNbrEpisode()));
    	seasonnum.setText(Integer.toString(season1.getNum()));
    	
    	
    	
    }

}
