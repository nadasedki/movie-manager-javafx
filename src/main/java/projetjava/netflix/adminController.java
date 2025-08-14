package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import entities.Film;
import entities.Serie;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import service.filmService;
import service.serieService;

public class adminController implements Initializable {
	@FXML
	private ImageView admin;

	@FXML
	private HBox bestMovies;

	@FXML
	private ImageView logout;
	@FXML
	private HBox bestMovies1;
	@Override
	public void initialize(URL location, ResourceBundle resources) {

		try {
			for (Film n : filmService.bestFilm()) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("movieCard.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				bestmoviesController bestmov = fxmlLoader.getController();
				bestmov.setData(n);
				
				bestMovies.getChildren().add(cardBox);

			}
		
			for (Serie h : serieService.bestSerie()) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("ShowCard.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				showController bestshow = fxmlLoader.getController();
				bestshow.setData(h);
				bestMovies1.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}

	}

	
	

}
