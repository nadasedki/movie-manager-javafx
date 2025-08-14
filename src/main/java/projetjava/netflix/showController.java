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


public class showController {
	
	 
	@FXML
	    private Button bot;

	    @FXML
	    private Label episode;

	    @FXML
	    private ImageView image;

	    @FXML
	    private Label nb;

	    @FXML
	    private Label note;

	    @FXML
	    private Label rea;

	    @FXML
	    private Label season;

	    @FXML
	    private Label titre;
	    @FXML
	    private HBox shows;
	   
	    private Serie n;
	    @SuppressWarnings("exports")
		public static Serie ss=new Serie();
	  @FXML
	    void switchToSecondary(ActionEvent event) throws IOException {
		  System.out.println(n);
		  
		  
		  ss.setNbSaison(n.getNbSaison());
		  ss.setLesSaisons(n.getLesSaisons());
		  ss.setNbEpisode(n.getNbEpisode());
		  ss.setNote(n.getNote());
		  ss.setNom(n.getNom());
		  ss.setRealisateur(n.getRealisateur());
		  ss.setPhoto(n.getPhoto());
		  System.out.println(ss);
		  App.setRoot("moreInfo");
		  
		 
		  
	    }
	  private String[]colors= {"FAE6B1"};

	



	    
		
		@SuppressWarnings("exports")
		public void setData(Serie n) {
	    	
			this.n=n;
			try {
	    	InputStream stream;
	    	
			
			stream = new FileInputStream(n.getPhoto().getPhotoPath());
			
	    	Image image1=new Image(stream);
	    	image.setImage(image1);
	    	note.setText(Double.toString(n.getNote()));
	    	episode.setText(Integer.toString((n.getNbEpisode())));
	    	titre.setText(n.getNom());
	    	nb.setText(Integer.toString(n.getNbVotant()));
	    	rea.setText(n.getRealisateur().getNom());
	    	season.setText(Integer.toString(n.getNbSaison()));
	    	shows.setStyle("-fx-background-color: #"+colors[(int)(Math.random()*colors.length)]+";"+"-fx-background-radius: 15;"+"-fx-effect:dropShadown(three-pass-box,rgba(0,0,0,0),10,10,0,10);");
	    	} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

}
