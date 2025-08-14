package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import entities.Film;
import entities.Serie;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import service.ActeurService;
import service.GenreService;
import service.filmService;
import service.serieService;

public class UserController implements Initializable {
	 @FXML
	    private HBox BestMovies;

	    @FXML
	    private HBox BestTvShows;

	    @FXML
	    private HBox RecomendTV;

	    @FXML
	    private Button acc;

	    @FXML
	    private ImageView bye;

	    @FXML
	    private Button favac;

	    @FXML
	    private Button favg;

	    @FXML
	    private Button favmv;

	    @FXML
	    private Button favtv;

	    @FXML
	    private HBox newMovies;

	    @FXML
	    private HBox newTvShows;

	    @FXML
	    private Button notif;

	    @FXML
	    private Button plan;

	    @FXML
	    private HBox recomendMovie;

	    @FXML
	    private Button search;
	    @FXML
	    void FavGenre(ActionEvent event) {
	    	try {
				App.setRoot("GenrePreflist");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void account(ActionEvent event) {
	    	
	    }

	    @FXML
	    void bye(MouseEvent event) {
	    	
	    }

	    @FXML
	    void favActor(ActionEvent event) {
	    	try {
				App.setRoot("ActoPreflist");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void favMovies(ActionEvent event) {
	    	try {
				App.setRoot("MoviesPreflist");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void favtvShows(ActionEvent event) {
	    	try {
				App.setRoot("TvShowPreflist");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void notif(ActionEvent event) {
	    	try {
				App.setRoot("Notif_list");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void planning(ActionEvent event) {
	    	try {
				App.setRoot("Plan");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void search(ActionEvent event) throws IOException {
	    	App.setRoot("rechercher");

	    }
    List<Button> buttons = Arrays.asList(acc, favac, favg,favmv,favtv,notif,plan,search);
    

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		recentlyAddedMovies();
		RecommandedForUMovies();
		BestMovies();
		recentlyAddedTV();
		BestTV();
		RecommandedForUTV();
		
		
	}
	public void recentlyAddedTV() {
		try {
		for (Serie h : serieService.RecentlyAdded()) {
			FXMLLoader fxmlLoader = new FXMLLoader();
			fxmlLoader.setLocation(getClass().getResource("ShowCard3.fxml"));

			HBox cardBox;

			cardBox = fxmlLoader.load();
			cardBox.setPadding(new Insets(0,20,0,20));

			showController bestshow = fxmlLoader.getController();
			bestshow.setData(h);
			newTvShows.getChildren().add(cardBox);

		}
	} catch (IOException e) {
		System.out.println("shiiit");
		e.printStackTrace();
	}
	}
	public void BestTV() {
		try {
		for (Serie h : serieService.bestSerie()) {
			FXMLLoader fxmlLoader = new FXMLLoader();
			fxmlLoader.setLocation(getClass().getResource("ShowCard3.fxml"));

			HBox cardBox;

			cardBox = fxmlLoader.load();
			cardBox.setPadding(new Insets(0,20,0,20));

			showController bestshow = fxmlLoader.getController();
			bestshow.setData(h);
			BestTvShows.getChildren().add(cardBox);

		}
	} catch (IOException e) {
		System.out.println("shiiit");
		e.printStackTrace();
	}
	}
	public void RecommandedForUTV() {
		try {
			for (Serie h : serieService.RecomendedMovies(GenreService.getFavGenre(LoginUserController.user.getId()), ActeurService.getFavActor(LoginUserController.user.getId()))) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("ShowCard3.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				showController bestshow = fxmlLoader.getController();
				bestshow.setData(h);
				RecomendTV.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}
		
	}
	public void recentlyAddedMovies() {
		try {
			for (Film n : filmService.RecentlyAdded()) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("movieCard2.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				movieUserController bestmov = fxmlLoader.getController();
				bestmov.setData(n);
				
				newMovies.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}
		
	}
	public void RecommandedForUMovies() {
		try {
			
			for (Film n : filmService.RecomendedMovies(GenreService.getFavGenre( LoginUserController.user.getId()), ActeurService.getFavActor(LoginUserController.user.getId()))) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("movieCard2.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				movieUserController bestmov = fxmlLoader.getController();
				bestmov.setData(n);
				
				recomendMovie.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}
		
	}
	public void BestMovies() {
		try {
			
			for (Film n : filmService.bestFilm()) {
				FXMLLoader fxmlLoader = new FXMLLoader();
				fxmlLoader.setLocation(getClass().getResource("movieCard2.fxml"));

				HBox cardBox;

				cardBox = fxmlLoader.load();
				cardBox.setPadding(new Insets(0,20,0,20));

				movieUserController bestmov = fxmlLoader.getController();
				bestmov.setData(n);
				
				BestMovies.getChildren().add(cardBox);

			}
		} catch (IOException e) {
			System.out.println("shiiit");
			e.printStackTrace();
		}
		
	}



}
