package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import dao.ActeurDao;
import dao.filmDao;
import entities.Acteur;
import entities.Film;
import entities.Serie;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import service.ActeurService;
import service.filmService;
import service.serieService;


public class TvshowprefADDController implements Initializable {
	  @FXML
	    private Label Age;

	    @FXML
	    private TableView<Serie> all;

	    @FXML
	    private Button back;

	    @FXML
	    private Label email;

	    @FXML
	    private TableView<Serie> fav;

	    @FXML
	    private Label genre;

	    @FXML
	    private ImageView img;

	    @FXML
	    private Label messg;

	    @FXML
	    private Label name;

	    @FXML
	    private TableColumn<Serie, String> nameCol1;

	    @FXML
	    private TableColumn<Serie, String> nameall;

	  
	    ObservableList <Serie> list =FXCollections.observableArrayList();
	    ObservableList <Serie> listf =FXCollections.observableArrayList();

	    

	    @FXML
	    void remove(ActionEvent event) {
	    	//exist.setText("");
	    	Serie act = fav.getSelectionModel().getSelectedItem();
	    	 if(listf.contains(act) )
	    	 {
	    		 listf.remove(act) ;
	    		 messg.setText("Movie is removed from your favorits");
	    	 }else {
	    		// messg.setText("Actor is already");
	    	 }
	    	
	    }
	    @FXML
	    void AddActeurPrincipale(ActionEvent event) {
	    	Serie act = all.getSelectionModel().getSelectedItem();
	    	 if(!listf.contains(act)  )
		        {
	    		 listf.add(act);
	    		 messg.setText("Movie is added to your favorits");
	    	}else {
	    		messg.setText("Movie is already in the favorits ");
	    	 }
	    }
	    
	    @FXML
	    void save(ActionEvent event) {
	    	serieService.addseriepref(listf);
	    	//filmService.filmfavadd(listf);;
	    	//messg.setText(s);
	    	
	    }
	    @FXML
	    void back(ActionEvent event) {
	    	try {
				App.setRoot("utilisateur");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
	    Integer index;
	    @FXML
	    void getItem(MouseEvent event) {
	    	
	    	messg.setText("");
	    	
	    	
	    	
	    	//listf.addAll(ActeurService.ActeurPref);
			nameCol1.setCellValueFactory(new PropertyValueFactory<>("nom"));
			
			//fav.setItems(listf);
			
			Serie act = all.getSelectionModel().getSelectedItem();
	    	if (act!=null) {
	    		InputStream stream = null;
		    	
				
				try {
					stream = new FileInputStream(act.getPhoto().getPhotoPath());
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
		    	Image image1=new Image(stream);
		    	img.setImage(image1);
	    	name.setText(act.getNom());
	    	
	    	email.setText(String.valueOf(act.getNote()));
	    	genre.setText(act.getGenre().getName());
	    	}else {
	    		act=fav.getSelectionModel().getSelectedItem();
	    	}
	       
	        if(listf.contains(act) )
	        {
	        	messg.setText("Movie is in your favorits");
	        }
	        
	        
	      
	    }
		@Override
		public void initialize(URL location, ResourceBundle resources) {
			
			//list.addAll(filmDao.getAllFilm());
			nameall.setCellValueFactory(new PropertyValueFactory<>("nom"));
		
			all.setItems(list);
			
			//listf.addAll(filmDao.getPrefFilm(LoginUserController.user.getId()));
			nameCol1.setCellValueFactory(new PropertyValueFactory<>("nom"));
			
			fav.setItems(listf);
		}
    }