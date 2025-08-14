package entities;

import java.util.Date;

public class Adjudicataire {
	
	protected int id;
	protected String password;
	protected String prenom;
	protected String nom;
	protected String email;
	protected Date date_naissance;
	

	public Adjudicataire(int id, String password, String prenom, String nom, String email, Date date_naissance) {
		super();
		this.id = id;
		this.password = password;
		this.prenom = prenom;
		this.nom = nom;
		this.email = email;
		this.date_naissance = date_naissance;
	}

	public Adjudicataire() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getDate_naissance() {
		return date_naissance;
	}

	public void setDate_naissance(Date date_naissance) {
		this.date_naissance = date_naissance;
	}

	public Adjudicataire(int id, String password, String nom, String email, Date date_naissance) {
		super();
		this.id = id;
		this.password = password;
		this.nom = nom;
		this.email = email;
		this.date_naissance = date_naissance;
	}
	@Override
	public String toString() {
		return "Adjudicataire [id=" + id + ", password=" + password + ", nom=" + nom + ", email=" + email
				+ ", date_naissance=" + date_naissance + "]";
	}

}
