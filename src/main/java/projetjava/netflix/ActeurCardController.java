package projetjava.netflix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

import entities.Acteur;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import service.ActeurService;

public class ActeurCardController {

    @FXML
    private ImageView img;

    @FXML
    private Label lastname;

    @FXML
    private Label name;

    @FXML
    private Label role;
    @SuppressWarnings("exports")
	public void SetData(Acteur a) {
    	InputStream stream;
		
		try {
			stream = new FileInputStream(a.getImg().getPhotoPath());
		
		
    	Image image1=new Image(stream);
    	img.setImage(image1);
    	lastname.setText(a.getNom());
    	name.setText(a.getPrenom());
    	//role.setText(ActeurService.getroleActeur(a,ShowUserController.serie));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
	@SuppressWarnings("exports")
	public void SetDataMov(Acteur a) {
		// TODO Auto-generated method stub
InputStream stream;
		
		try {
			stream = new FileInputStream(a.getImg().getPhotoPath());
		
		
    	Image image1=new Image(stream);
    	img.setImage(image1);
    	lastname.setText(a.getNom());
    	name.setText(a.getPrenom());
    	role.setText(ActeurService.getroleActeur(a,movieUserController.film));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
