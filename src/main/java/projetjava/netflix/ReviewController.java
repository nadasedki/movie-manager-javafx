package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;

public class ReviewController implements Initializable{

    @FXML
    private TextField note;
    public static boolean Movie;
    public static boolean Serie;
    public static boolean Saison;
    public static boolean Episode;

    @FXML
    void back(ActionEvent event) throws IOException {
    	if (Movie==true) {
    		App.setRoot("MoreInfoUserMovie");
    		Movie=false;
    	}
    	else {
    		App.setRoot("moreInfoUserSerie");
    		Saison=false;
    		Serie=false;
    		Episode=false;
    	}

    }

    @FXML
    void save(ActionEvent event) {

    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		
	}
    

}
