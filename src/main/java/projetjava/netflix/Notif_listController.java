package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import entities.Episode;

//import org.fsb.projetjavafx.App;


import entities.Notification;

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
import service.Notif_service;


public class Notif_listController implements Initializable {
	   @FXML
	    private TableColumn<Notification, String> ShowCol;

	    @FXML
	    private Button back;

	    @FXML
	    private TableColumn<Notification, Integer> episodecol;

	    @FXML
	    private Label exist;

	    @FXML
	    private Label messg;

	    @FXML
	    private Label note;

	    @FXML
	    private Label num;

	    @FXML
	    private TableColumn<Notification, Integer> seasonCol;
	    ObservableList <Notification> list =FXCollections.observableArrayList();
	    @FXML
	    private TableView<Notification> table;

	    @FXML
	    void back(ActionEvent event) {
	    	try {
				App.setRoot("utilisateur");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void comment(ActionEvent event) {
	    	try {
				App.setRoot("utilisateur");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void getItem(MouseEvent event) {
	    	
	    	Notification n = table.getSelectionModel().getSelectedItem();
	    	num.setText(String.valueOf(n.getNumepi()));
	    	note.setText(String.valueOf(n.getEpi().getNote()));
	    	//Age.setText( String.valueOf(age));
	    }

	    @FXML
	    void review(ActionEvent event) {
	    	try {
				App.setRoot("todo!!");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    @FXML
	    void watch(ActionEvent event) {
	    	try {
				App.setRoot("todo!!");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	    ///////////:
	    
	  
	    //////////////

		@Override
		public void initialize(URL location, ResourceBundle resources) {
			// true code list.addAll(Notif_service.listnotif());
			list.addAll(Notif_service.listnotif());
			ShowCol.setCellValueFactory(new PropertyValueFactory<Notification, String>("nomSerie"));
			seasonCol.setCellValueFactory(new PropertyValueFactory<Notification, Integer>("numSaison"));
			episodecol.setCellValueFactory(new PropertyValueFactory<Notification, Integer>("numepi"));
			
			
			table.setItems(list);
		}
    }