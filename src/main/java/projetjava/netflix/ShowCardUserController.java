package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import entities.Serie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;


public class ShowCardUserController {
	  @FXML
	    private Label episode;

	    @FXML
	    private Label genre;

	    @FXML
	    private ImageView image;

	    @FXML
	    private Label note;

	    @FXML
	    private Label producer;

	    @FXML
	    private Label season;

	    @FXML
	    private Label titre;

	    @FXML
	    void cast(ActionEvent event) {

	    }

	    @FXML
	    void comment(ActionEvent event) throws IOException {
	    	App.setRoot("Comments");
	    	CommentsController.Serie=true;

	    }

	    @FXML
	    void review(ActionEvent event) throws IOException {
	    	App.setRoot("Review");
	    	ReviewController.Serie=true;

	    }
	    public void setData() {
	    	try {
				
	    		Serie n = ShowUserController.serie;
	    		System.out.println(n);
	        	InputStream stream;
	        	
	    		
	    		stream = new FileInputStream(n.getPhoto().getPhotoPath());
	    		
	        	Image image1=new Image(stream);
	        	image.setImage(image1);
	        	note.setText(Double.toString(n.getNote()));
	        	episode.setText(Integer.toString((n.getNbEpisode())));
	        	titre.setText(n.getNom());
	        	producer.setText(n.getRealisateur().getNom());
	        	season.setText(Integer.toString(n.getNbSaison()));
	        	genre.setText(n.getGenre().getName());
	        	
	        	} catch (FileNotFoundException e) {
	    			// TODO Auto-generated catch block
	    			e.printStackTrace();
	    		}

	    	
	    }
}
