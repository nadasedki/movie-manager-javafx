package projetjava.netflix;

import java.io.IOException;



import entities.Commentaire;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import service.CommentaireService;

public class MyCommentsController {

    @FXML
    private TextArea comment;
    @SuppressWarnings("exports")
	public static Commentaire cmt;
    private Commentaire c;

    @FXML
    void delete(ActionEvent event) throws IOException {
    	cmt=c;
    	CommentaireService.DeleteComment(cmt);
    	App.setRoot("Comments");

    }

    @FXML
    void save(ActionEvent event) throws IOException {
    	cmt=c;
    	CommentaireService.SaveComment(cmt);
    	App.setRoot("Comments");

    }
    
    @SuppressWarnings("exports")
	public void SetData( Commentaire c) {
    	this.c=c;
    	comment.setText(c.getText());
    }
}
 