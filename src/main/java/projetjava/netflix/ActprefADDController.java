package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.Calendar;
import java.util.Date;
import java.util.ResourceBundle;

import dao.ActeurDao;
import entities.Acteur;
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


public class ActprefADDController implements Initializable {
	  @FXML
	    private Label Age;

	    @FXML
	    private Label Surname;

	    @FXML
	    private TableColumn<Acteur, String> SurnameCol1;

	    @FXML
	    private TableView<Acteur> all;

	    @FXML
	    private Button back;

	    @FXML
	    private Label email;

	    @FXML
	    private TableView<Acteur> fav;

	    @FXML
	    private Label messg;

	    @FXML
	    private Label name;

	    @FXML
	    private TableColumn<Acteur, String> nameCol;

	    @FXML
	    private TableColumn<Acteur, String> nameCol1;
	    @FXML
	    private TableColumn<Acteur, String> nameall;

	    @FXML
	    private TableColumn<Acteur, String> sall;

	   

	  

	  
	    ObservableList <Acteur> list =FXCollections.observableArrayList();
	    ObservableList <Acteur> listf =FXCollections.observableArrayList();

	    ///////////:
	    
	    //////////////

	    @FXML
	    void remove(ActionEvent event) {
	    	//exist.setText("");
	    	Acteur act = fav.getSelectionModel().getSelectedItem();
	    	 if(listf.contains(act) )
	    	 {
	    		 listf.remove(act) ;
	    		 messg.setText("Actor is removed from your favorits");
	    	 }else {
	    		// messg.setText("Actor is already");
	    	 }
	    	
	    }
	    @FXML
	    void AddActeurPrincipale(ActionEvent event) {
	    	Acteur act = all.getSelectionModel().getSelectedItem();
	    	 if(!listf.contains(act)  )
		        {
	    		 listf.add(act);
	    		 messg.setText("Actor is added to your favorits");
	    	}else {
	    		messg.setText("Actor is already in the favorits ");
	    	 }
	    }
	    
	    @FXML
	    void save(ActionEvent event) {
	    	ActeurService.ActeurPref =listf;
	    	if (ActeurService.AddprefAct()) {
	    		
	    	messg.setText(" saved ");}else {
	    		messg.setText(" Failed ");
	    	}
	    	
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
			SurnameCol1.setCellValueFactory(new PropertyValueFactory<>("prenom"));
			//fav.setItems(listf);
			
	    	Acteur act = all.getSelectionModel().getSelectedItem();
	    	if (act!=null) {
	    	Surname.setText(act.getNom());
	    	name.setText(act.getPrenom());
	        email.setText(act.getEmail());
	    	}else {
	    		act=fav.getSelectionModel().getSelectedItem();
	    	}
	        ////////////
	        // Example date of birth
	        Date birthdate = act.getDate_naissance(); // January 1st, 2000
	        
	        // Calculate age
	        Calendar birth = Calendar.getInstance();
	        birth.setTime(birthdate);
	        Calendar today = Calendar.getInstance();
	        int age = today.get(Calendar.YEAR) - birth.get(Calendar.YEAR);
	        if (today.get(Calendar.DAY_OF_YEAR) < birth.get(Calendar.DAY_OF_YEAR)) {
	            age--;
	        }
	        Age.setText( String.valueOf(age));
	        if(listf.contains(act) )
	        {
	        	messg.setText("Actor is in your favorits");
	        }
	        
	        
	        
	        //////////////
	      
	    }
		@Override
		public void initialize(URL location, ResourceBundle resources) {
			
			list.addAll(ActeurDao.getActeurs());
			nameall.setCellValueFactory(new PropertyValueFactory<>("nom"));
			sall.setCellValueFactory(new PropertyValueFactory<>("prenom"));
			all.setItems(list);
			
			listf.addAll(ActeurDao.getActeursp());
			nameCol1.setCellValueFactory(new PropertyValueFactory<>("nom"));
			SurnameCol1.setCellValueFactory(new PropertyValueFactory<>("prenom"));
			fav.setItems(listf);
		}
    }