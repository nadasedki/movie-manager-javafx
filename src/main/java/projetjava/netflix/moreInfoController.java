package projetjava.netflix;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import entities.Episode;
import entities.Saison;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class moreInfoController implements Initializable{
	   @FXML
	    private VBox lesSaisons;
	    @FXML
	    private VBox jnab;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		try {
			
			FXMLLoader fxmlLoader2 = new FXMLLoader();
			fxmlLoader2.setLocation(getClass().getResource("ShowCard2.fxml"));

			VBox cardBox2;

			
				cardBox2 = fxmlLoader2.load();
			
			cardBox2.setPadding(new Insets(0));

			Show2Controller epis = fxmlLoader2.getController();
			epis.setData();
			
			jnab.getChildren().add(cardBox2);

		
		
			
		for (Saison s : showController.ss.getLesSaisons()) {
			
			FXMLLoader fxmlLoader = new FXMLLoader();
			fxmlLoader.setLocation(getClass().getResource("seasonCard.fxml"));

			VBox cardBox;

			
				cardBox = fxmlLoader.load();
			
			cardBox.setPadding(new Insets(20));

			seasonController season = fxmlLoader.getController();
			season.setData(s);
			
			lesSaisons.getChildren().add(cardBox);
			
			
				
			for (Episode e: s.getEpisodes()) {
				FXMLLoader fxmlLoader1 = new FXMLLoader();
				fxmlLoader1.setLocation(getClass().getResource("episodeCard.fxml"));

				HBox cardBox1;

				
					cardBox1 = fxmlLoader1.load();
				
				cardBox1.setPadding(new Insets(20));

				episodeController epi = fxmlLoader1.getController();
				epi.setData(e);
				
				season.idk.getChildren().add(cardBox1);

			}}}
			 catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	}
		 @FXML
		    void toMain(ActionEvent event) throws IOException {
			 App.setRoot("admin");
			 

		    }


			
		
		
	}
	


