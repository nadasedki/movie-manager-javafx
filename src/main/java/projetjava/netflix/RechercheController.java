package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import entities.Acteur;
import entities.Film;
import entities.Serie;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import service.ActeurService;
import service.filmService;
import service.serieService;
import javafx.scene.control.ComboBox;

public class RechercheController implements Initializable{
	 @FXML
	    private Button btn;

	    @FXML
	    private Button btn1;

	    @FXML
	    private ComboBox<String> genre=new ComboBox<String>();

	    @FXML
	    private RadioButton movies;

	    @FXML
	    private TextField nom;

	    @FXML
	    private TextField prenom;

	    @FXML
	    private RadioButton show;

	    @FXML
	    private TextField title;

	    @FXML
	    private ComboBox<String> year=new ComboBox<String>();

	    @FXML
	    private ToggleGroup you;
	    @FXML
	    private GridPane hehe;

	    @FXML
	    void rechercher(ActionEvent event) {
	    	hehe.getChildren().clear();
	    	int column=0;
	    	int row=1;
	    	
	    	if (movies.isSelected()) {
	    		try {
	    			List<Film>fl=RechercheMovie();
	    			System.out.println(fl);
	    			for (Film n :RechercheMovie()) {
						FXMLLoader fxmlLoader = new FXMLLoader();
						fxmlLoader.setLocation(getClass().getResource("movieCard2.fxml"));

						HBox cardBox;

						cardBox = fxmlLoader.load();
						cardBox.setPadding(new Insets(0,20,0,20));

						movieUserController mov = fxmlLoader.getController();
						mov.setData(n);
						System.out.println(n);
						if (column==8) {column=0;
						++row;}
						
						hehe.add(cardBox,++column,row);
						GridPane.setMargin(cardBox, new Insets(10));

					}
				
				} catch (IOException e) {
					System.out.println("shiiit");
					e.printStackTrace();
				}
	    	}
	    	else 
	    		{
	    		try {
					for (Serie n :RechercheSerie()) {
						FXMLLoader fxmlLoader = new FXMLLoader();
						fxmlLoader.setLocation(getClass().getResource("ShowCard3.fxml"));

						HBox cardBox;

						cardBox = fxmlLoader.load();
						cardBox.setPadding(new Insets(0,20,0,20));

						ShowUserController mov = fxmlLoader.getController();
						mov.setData(n);
						
						if (column==8) {column=0;
						++row;}
						
						hehe.add(cardBox,column++,row);
						GridPane.setMargin(cardBox, new Insets(10));

					}
				
				} catch (IOException e) {
					System.out.println("shiiit");
					e.printStackTrace();
				}
	    		}
			

	    }

	    @FXML
	    void recherchetitre(ActionEvent event) {
	    	hehe.getChildren().clear();
		    
		    int column=0;
		    int row=1;
		    try {
    			List<Film>fl=filmService.searchList(title.getText());
    			System.out.println(fl);
    			for (Film n :fl) {
					FXMLLoader fxmlLoader = new FXMLLoader();
					fxmlLoader.setLocation(getClass().getResource("movieCard2.fxml"));

					HBox cardBox;

					cardBox = fxmlLoader.load();
					cardBox.setPadding(new Insets(0,20,0,20));

					movieUserController mov = fxmlLoader.getController();
					mov.setData(n);
					System.out.println(n);
					if (column==8) {column=0;
					++row;}
					
					hehe.add(cardBox,++column,row);
					GridPane.setMargin(cardBox, new Insets(10));

				}
			
			} catch (IOException e) {
				System.out.println("shiiit");
				e.printStackTrace();
			}
    
    		try {
				for (Serie n :serieService.searchList(title.getText())) {
					FXMLLoader fxmlLoader = new FXMLLoader();
					fxmlLoader.setLocation(getClass().getResource("ShowCard3.fxml"));

					HBox cardBox;

					cardBox = fxmlLoader.load();
					cardBox.setPadding(new Insets(0,20,0,20));

					ShowUserController mov = fxmlLoader.getController();
					mov.setData(n);
					
					if (column==8) {column=0;
					++row;}
					
					hehe.add(cardBox,column++,row);
					GridPane.setMargin(cardBox, new Insets(10));

				}
			
			} catch (IOException e) {
				System.out.println("shiiit");
				e.printStackTrace();
			}
    		}
		
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		searchButton();
		fillYears();
		fillGenre();   
	}
	private ObservableList<String> years(){
		 int currentYear = LocalDate.now().getYear();
		ObservableList<String>years=FXCollections.observableArrayList();
		for (int yearo = 1900; yearo <= currentYear; yearo++) {
			years.add(String.valueOf(yearo));
	      }
		return years;
	}
	private void fillYears() {
		year.getItems().addAll(years());
		year.setPromptText("Year");
	}
	private void fillGenre() {
		String[]genres= {"COMEDIE",
				"DRAMATIQUE",
				"POLICIER",
				"Action",
				"HISTORIQUE",
				"SCIENCE_FICTION"};
		genre.getItems().addAll((genres));
	genre.setPromptText("Genre");}
	private void searchButton() {
		InputStream stream;
		try {
		stream = new FileInputStream("C:/Users/eyana/eclipse-workspace/netflix/src/main/resources/images/icons8-search-48.png");
		Image image1=new Image(stream);
		ImageView view = new ImageView(image1);
		view.setFitHeight(48);
	    view.setPreserveRatio(true);
	 
	    //Attach image to the button
	    btn.setGraphic(view);
	    //Set the image to the top
	    btn.setContentDisplay(ContentDisplay.TOP);
	    stream = new FileInputStream("C:/Users/eyana/eclipse-workspace/netflix/src/main/resources/images/icons8-search-48.png");
		Image image=new Image(stream);
		ImageView view1 = new ImageView(image);
		view.setFitHeight(48);
	    view.setPreserveRatio(true);
	  //Attach image to the button
	    btn1.setGraphic(view1);
	    //Set the image to the top
	    btn1.setContentDisplay(ContentDisplay.TOP);
		
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}}
	private List<Film>RechercheMovie(){
		List<Film>movies=new ArrayList<>();
		List<Acteur>actors=new ArrayList<>();
		if((nom.getSelectedText().isBlank()==false)&&(prenom.getSelectedText().isBlank()==false))
		{System.out.println("hello");
			actors=ActeurService.getActorByNomEtPreNom(nom.getText().toString(),prenom.getText().toString());
			}
		else if((nom.getSelectedText().isBlank()==false))
			actors=ActeurService.getActorByNom(nom.getText().toString());		
		else if((prenom.getSelectedText().isBlank()==false))
					actors=ActeurService.getActorByPreNom(prenom.getText().toString());
		
		System.out.println(actors);
		movies=filmService.getFilmByActor(actors);
		System.out.println(movies);
		
		if ((genre.getSelectionModel().getSelectedItem()!=null))
			{
				movies=filmService.filterByGenre(movies,genre.getSelectionModel().getSelectedItem().toString());
				
				
			}
		if ((year.getSelectionModel().getSelectedItem()!=null))
			{
				movies=filmService.filterByYear(movies,year.getSelectionModel().getSelectedItem().toString());
			}
		return movies;
		}
	private List<Serie>RechercheSerie(){
		List<Serie>series=new ArrayList<>();
		List<Acteur>actors=new ArrayList<>();
		if((nom.getSelectedText()!=null)&&(prenom.getSelectedText()!=null))
			actors=ActeurService.getActorByNomEtPreNom(nom.getSelectedText().toString(),prenom.getSelectedText().toString());
		else if((nom.getSelectedText()!=null))
			actors=ActeurService.getActorByNom(nom.getSelectedText());		
		else if((prenom.getSelectedText()!=null))
					actors=ActeurService.getActorByPreNom(prenom.getSelectedText());
		
		series=serieService.getSerieByActor(actors);

		if ((genre.getSelectionModel().getSelectedItem()!=null))
			{
				series=serieService.filterByGenre(series,genre.getSelectionModel().getSelectedItem().toString());
			}
		if ((year.getSelectionModel().getSelectedItem()!=null))
			{
				series=serieService.filterByYear(series,year.getSelectionModel().getSelectedItem().toString());
			}
		return series;
		}

}
