package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

import entities.Serie;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Show2Controller {
    @FXML
    private Label episode;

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
    public void setData() {
    	
		
		try {
			
		Serie n = showController.ss;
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
    	
    	} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

}}
