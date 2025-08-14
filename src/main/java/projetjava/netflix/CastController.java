package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import entities.Acteur;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import service.ActeurService;

public class CastController implements Initializable{
	   @FXML
	    private Label ShowName;

	    @FXML
	    private HBox actors;

		@Override
		public void initialize(URL location, ResourceBundle resources) {
			ShowName.setText(ShowUserController.serie.getNom());
			try {
			for (Acteur a : ActeurService.getActorsByShow(ShowUserController.serie)) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("ActeurCard.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				ActeurCardController bestshow = fxmlLoader.getController();
				bestshow.SetData(a);
				actors.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}
			
		}

}
