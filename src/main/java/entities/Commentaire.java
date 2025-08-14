package entities;

public class Commentaire {
	private int idCommentaire ;
	private String text;
	private Utilisateur user;
	public Commentaire(int idCommentaire, String text, Utilisateur user) {
		super();
		this.idCommentaire = idCommentaire;
		this.text = text;
		this.user = user;
	}
	public Commentaire() {
		// TODO Auto-generated constructor stub
	}
	public int getIdCommentaire() {
		return idCommentaire;
	}
	public void setIdCommentaire(int idCommentaire) {
		this.idCommentaire = idCommentaire;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public Utilisateur getUser() {
		return user;
	}
	public void setUser(Utilisateur user) {
		this.user = user;
	}
	
	
	
}
