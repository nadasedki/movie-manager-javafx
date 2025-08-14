package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import dao.ActeurDao;

import entities.Acteur;
import entities.Genre;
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
import javafx.scene.input.MouseEvent;
import service.ActeurService;
import service.GenreService;


public class GenreprefADDController implements Initializable {
	 @FXML
	    private TableView<Genre> all;

	    @FXML
	    private Button back;

	    @FXML
	    private TableView<Genre> fav;

	    @FXML
	    private Label messg;

	    @FXML
	    private TableColumn<Genre, String> nameCol1;

	    @FXML
	    private TableColumn<Genre, String> nameall;

	   

	  

	  

	  

	  
	    ObservableList <Genre> list =FXCollections.observableArrayList();
	    ObservableList <Genre> listf =FXCollections.observableArrayList();

	    ///////////:
	    
	    //////////////

	    @FXML
	    void remove(ActionEvent event) {
	    	//exist.setText("");
	    	Genre act = fav.getSelectionModel().getSelectedItem();
	    	 if(listf.contains(act) )
	    	 {
	    		 listf.remove(act) ;
	    		 messg.setText("Genre is removed from your favorits");
	    	 }else {
	    		// messg.setText("Actor is already");
	    	 }
	    	
	    }
	    @FXML
	    void AddActeurPrincipale(ActionEvent event) {
	    	Genre act = all.getSelectionModel().getSelectedItem();
	    	 if(!listf.contains(act)  )
		        {
	    		 listf.add(act);
	    		 messg.setText("Genre is added to your favorits");
	    	}else {
	    		messg.setText("Genre is already in the favorits ");
	    	 }
	    }
	    
	    @FXML
	    void save(ActionEvent event) {
	    	GenreService.AddFavGenre(listf);
	    	//String s =GenreService.AddFavGenre(listf);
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
			//nameCol1.setCellValueFactory(new PropertyValueFactory<>("name"));
			
			//fav.setItems(listf);
			
	    	Genre act = all.getSelectionModel().getSelectedItem();
	    	
	        ////////////
	       
	        if(listf.contains(act) )
	        {
	        	messg.setText("Genre is in your favorits");
	        }
	       
	       
	    }
		@Override
		public void initialize(URL location, ResourceBundle resources) {
			
			list.addAll(GenreService.getAllGenre());
			nameall.setCellValueFactory(new PropertyValueFactory<>("name"));
			
			all.setItems(list);
			listf.addAll(GenreService.getFavGenre(1));
			//listf.addAll(GenreService.getFavGenre(LoginUserController.user.getId()));
			nameCol1.setCellValueFactory(new PropertyValueFactory<>("name"));
			
			fav.setItems(listf);
		}
    }