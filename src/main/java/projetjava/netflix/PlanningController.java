package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import entities.Notification;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import service.Planning_service;

public class PlanningController implements Initializable{
	   @FXML
	    private Button back;

	    @FXML
	    private GridPane hehe;
	    
	    @FXML
	    void back(ActionEvent event) {
	    	try {
				App.setRoot("utilisateur");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
		@Override
		public void initialize(URL location, ResourceBundle resources) {
			hehe.getChildren().clear();
	    	int column=0;
	    	int row=1;
	    	
	    	
	    		try {
	    			List<Notification>fl=Planning_service.listnotif();
	    			
	    			System.out.println(fl);
	    			for (Notification n :fl) {
						FXMLLoader fxmlLoader = new FXMLLoader();
						fxmlLoader.setLocation(getClass().getResource("notifCard.fxml"));

						VBox cardBox;

						cardBox = fxmlLoader.load();
						cardBox.setPadding(new Insets(0,20,0,20));

						NotifcardController mov = fxmlLoader.getController();
						mov.setData(n);
						System.out.println(n);
						if (column==3) {column=0;
						++row;}
						
						hehe.add(cardBox,++column,row);
						GridPane.setMargin(cardBox, new Insets(10));

					}
				
				} catch (IOException e) {
					System.out.println("no new episodes ");
					e.printStackTrace();
				}
	    	}
			
		}


	


