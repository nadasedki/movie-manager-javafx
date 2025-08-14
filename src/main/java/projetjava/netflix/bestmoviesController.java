package projetjava.netflix;

import entities.Film;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class bestmoviesController {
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

    @FXML
    private Label vue;
    
    private String[]colors= {"FAE6B1"};
    
    @SuppressWarnings("exports")
	public void setData(Film movie) {
    	try {
    	InputStream stream;
		
		stream = new FileInputStream(movie.getPhoto().getPhotoPath());
		
    	Image image1=new Image(stream);
    	image.setImage(image1);
    	note.setText(Double.toString(movie.getNote()));
    	producteur.setText(movie.getRealisateur().getNom());
    	titre.setText(movie.getNom());
    	vue.setText(Integer.toString(movie.getVue()));
    	box.setStyle("-fx-background-color: #"+colors[(int)(Math.random()*colors.length)]+";"+"-fx-background-radius: 15;"+"-fx-effect:dropShadown(three-pass-box,rgba(0,0,0,0),10,10,0,10);");
    	} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
