package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import entities.Serie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class ShowUserController {
	  @FXML
	    private Button bot;

	    @FXML
	    private Label episode;

	    @FXML
	    private ImageView image;

	    @FXML
	    private Label note;

	    @FXML
	    private Label rea;

	    @FXML
	    private Label season;

	    @FXML
	    private HBox shows;

	    @FXML
	    private Label titre;
	    private Serie s;
	    @SuppressWarnings("exports")
		public static Serie serie=new Serie();

	    @FXML
	    void switchToSecondary(ActionEvent event) throws IOException {
	    	serie=s;
	    	App.setRoot("moreInfoUserSerie");

	    }
@SuppressWarnings("exports")
public void setData(Serie n) {
	    	s=n;
			
			try {
	    	InputStream stream;
	    	
			
			stream = new FileInputStream(n.getPhoto().getPhotoPath());
			
	    	Image image1=new Image(stream);
	    	image.setImage(image1);
	    	note.setText(Double.toString(n.getNote()));
	    	episode.setText(Integer.toString((n.getNbEpisode())));
	    	titre.setText(n.getNom());
	    	rea.setText(n.getRealisateur().getNom());
	    	season.setText(Integer.toString(n.getNbSaison()));
	    
	    	} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

}
