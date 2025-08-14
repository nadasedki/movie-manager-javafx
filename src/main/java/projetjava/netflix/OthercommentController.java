package projetjava.netflix;

import entities.Commentaire;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class OthercommentController {
	 @FXML
	    private Label commentaire;

	    @FXML
	    private Label userEmail;
	    @SuppressWarnings("exports")
		public void SetData(Commentaire c) {
	    	commentaire.setText(c.getText());
	    	userEmail.setText(c.getUser().getEmail());
	    	
	    }
}
