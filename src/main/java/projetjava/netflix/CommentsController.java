package projetjava.netflix;

import java.io.IOException;
import java.net.URL;
import entities.Commentaire;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import service.CommentaireService;

public class CommentsController implements Initializable{

    public static boolean Movie;
    public static boolean Serie;
    public static boolean Saison;
    public static boolean Episode;

	@FXML
    private TextArea newC;

    @FXML
    private VBox otherComments;

    @FXML
    private VBox yourComment;

    @FXML
    void save(ActionEvent event) {
    	Commentaire c=new Commentaire();
    	c.setText(newC.getText());
    	c.setUser(LoginUserController.user);
    	CommentaireService.SaveNewComment(c);

    }
    @FXML
    void Back(ActionEvent event) throws IOException {
    	if (Movie==true) {
    		App.setRoot("MoreInfoUserMovie");
    		Movie=false;
    	}
    	else {
    		App.setRoot("moreInfoUserSerie");
    		Saison=false;
    		Serie=false;
    		Episode=false;
    	}

    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		// TODO Auto-generated method stub
		try {
		for (Commentaire c : CommentaireService.MyComments(LoginUserController.user)) {
			FXMLLoader fxmlLoader = new FXMLLoader();
			fxmlLoader.setLocation(getClass().getResource("MyComment.fxml"));

			HBox cardBox;

			
				cardBox = fxmlLoader.load();
			
			cardBox.setPadding(new Insets(0,20,0,20));

			MyCommentsController cm = fxmlLoader.getController();
			cm.SetData(c);
			
			yourComment.getChildren().add(cardBox);

		}
	
		for (Commentaire c : CommentaireService.OtherComments(LoginUserController.user)) {
			FXMLLoader fxmlLoader = new FXMLLoader();
			fxmlLoader.setLocation(getClass().getResource("OtherComment.fxml"));

			HBox cardBox;

			cardBox = fxmlLoader.load();
			cardBox.setPadding(new Insets(0,20,0,20));

			OthercommentController cm = fxmlLoader.getController();
			cm.SetData(c);
			
			otherComments.getChildren().add(cardBox);

		}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		
	}

}
