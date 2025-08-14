package entities;

import java.util.List;

public class Show {
protected int id ;
protected String nom ;
protected Producteur realisateur ;
protected int annee_sortie ;
protected String Langue ;
protected String pays ;
protected Photo photo;
protected Video synopsis;
protected Genre genre;
protected double note;
protected int nbVotant;

protected List<Acteur>ActeurPrincipale;
protected List<Acteur>ActeurSecondaire;
protected List<Commentaire>avis;
public Show() {
	super();
}
public int getId() {
	return id;
}
public void setId(int i) {
	this.id = i;
}
public String getNom() {
	return nom;
}
public void setNom(String nom) {
	this.nom = nom;
}
public Producteur getRealisateur() {
	return realisateur;
}
public void setRealisateur(Producteur realisateur) {
	this.realisateur = realisateur;
}
public int getAnnee_sortie() {
	return annee_sortie;
}
public void setAnnee_sortie(int annee_sortie) {
	this.annee_sortie = annee_sortie;
}
public String getLangue() {
	return Langue;
}
public void setLangue(String langue) {
	Langue = langue;
}
public String getPays() {
	return pays;
}
public void setPays(String pays) {
	this.pays = pays;
}
public Photo getPhoto() {
	return photo;
}
public void setPhoto(Photo photo) {
	this.photo = photo;
}
public Video getSynopsis() {
	return synopsis;
}
public void setSynopsis(Video synopsis) {
	this.synopsis = synopsis;
}
public Genre getGenre() {
	return genre;
}
public void setGenre(Genre genre) {
	this.genre = genre;
}
public double getNote() {
	return note;
}
public void setNote(double note) {
	this.note = note;
}
public int getNbVotant() {
	return nbVotant;
}
public void setNbVotant(int nbVotant) {
	this.nbVotant = nbVotant;
}
public List<Acteur> getActeurPrincipale() {
	return ActeurPrincipale;
}
public void setActeurPrincipale(List<Acteur> acteurPrincipale) {
	ActeurPrincipale = acteurPrincipale;
}
public List<Acteur> getActeurSecondaire() {
	return ActeurSecondaire;
}
public void setActeurSecondaire(List<Acteur> acteurSecondaire) {
	ActeurSecondaire = acteurSecondaire;
}
public List<Commentaire> getAvis() {
	return avis;
}
public void setAvis(List<Commentaire> avis) {
	this.avis = avis;
}

}