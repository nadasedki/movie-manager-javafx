package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import entities.Acteur;
import entities.Film;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import service.ActeurService;
import service.EpisodeService;
import service.filmService;

public class MovieMoreInfoController implements Initializable{
	 @FXML
	    private HBox cast;

	    @FXML
	    private Button comments;

	    @FXML
	    private Label duree;

	    @FXML
	    private Label genre;

	    @FXML
	    private Label producteur;

	    @FXML
	    private Label resume;

	    @FXML
	    private Button review;

	    @FXML
	    private Label titre;

	    @FXML
	    private Button watch;

	    @FXML
	    void comments(ActionEvent event) throws IOException {
	    	App.setRoot("Comments");
	    	CommentsController.Movie=true;

	    }

	    @FXML
	    void review(ActionEvent event) throws IOException {
	    	App.setRoot("Review");
	    	ReviewController.Movie=true;

	    }

	    @FXML
	    void watch(ActionEvent event) {
	    	filmService.AddVue(movieUserController.film);

	    }

		@Override
		public void initialize(URL location, ResourceBundle resources) {
			
			setData();
			try {
				for (Acteur a : ActeurService.getActorsByMovie(movieUserController.film)) {
					FXMLLoader fxmlLoader = new FXMLLoader();
					fxmlLoader.setLocation(getClass().getResource("ActeurCard.fxml"));

					VBox cardBox;

					cardBox = fxmlLoader.load();
					cardBox.setPadding(new Insets(0,20,0,20));

					ActeurCardController bestshow = fxmlLoader.getController();
					bestshow.SetDataMov(a);
					cast.getChildren().add(cardBox);

				}
			} catch (IOException e) {
				System.out.println("shiiit");
				e.printStackTrace();
			}
			
		}
		private void setData() {
			Film f=movieUserController.film;
			duree.setText(Integer.toString(f.getDuree()));
			genre.setText(f.getGenre().getName());
			producteur.setText(f.getRealisateur().getNom());
			resume.setText(f.getResume());
			titre.setText(f.getNom());
		}

}
