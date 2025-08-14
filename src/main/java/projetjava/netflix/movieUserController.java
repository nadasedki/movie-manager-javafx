package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import entities.Film;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class movieUserController {
	 @FXML
	    private Button bot;

	    @FXML
	    private HBox box;

	    @FXML
	    private ImageView image;

	    @FXML
	    private Label note;

	    @FXML
	    private Label producteur;

	    @FXML
	    private Label titre;
	    private Film f;
	    @SuppressWarnings("exports")
		public static Film film=new Film();
	    @FXML
	    void switchtomore(ActionEvent event) throws IOException {
	    	film=f;
	    	
	    	App.setRoot("MoreInfoUserMovie");

	    }
	    @SuppressWarnings("exports")
		public void setData(Film movie) {
	    	f=movie;
	    	try {
	    	InputStream stream;
			
			stream = new FileInputStream(movie.getPhoto().getPhotoPath());
			
	    	Image image1=new Image(stream);
	    	image.setImage(image1);
	    	note.setText(Double.toString(movie.getNote()));
	    	producteur.setText(movie.getRealisateur().getNom());
	    	titre.setText(movie.getNom());
	    	
	    	} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	    }}
