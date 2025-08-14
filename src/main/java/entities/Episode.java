package entities;

import java.util.Date;
import java.util.List;

public class Episode {
private int id;	
private  int num  ;
private Video synopsis;
private String resume ;
private Date dat_diff ;
private int vue;
private float note;
private int nbVotant;
private List<Commentaire>avis;


public Episode(int id, int num, Video synopsis, String resume, Date dat_diff, int vue, float note, int nbVotant,
		List<Commentaire> avis) {
	super();
	this.id = id;
	this.num = num;
	this.synopsis = synopsis;
	this.resume = resume;
	this.dat_diff = dat_diff;
	this.vue = vue;
	this.note = note;
	this.nbVotant = nbVotant;
	this.avis = avis;
}
public Episode() {
	super();
}
public Video getSynopsis() {
	return synopsis;
}
public void setSynopsis(Video synopsis) {
	this.synopsis = synopsis;
}
public String getResume() {
	return resume;
}
public void setResume(String resume) {
	this.resume = resume;
}
public Date getDat_diff() {
	return dat_diff;
}
public void setDat_diff(Date dat_diff) {
	this.dat_diff = dat_diff;
}
public int getVue() {
	return vue;
}
public void setVue(int vue) {
	this.vue = vue;
}
public List<Commentaire> getAvis() {
	return avis;
}
public void setAvis(List<Commentaire> avis) {
	this.avis = avis;
}
public int getNum() {
	return num;
}
public void setNum(int num) {
	this.num = num;
}
public int getNbVotant() {
	return nbVotant;
}
public void setNbVotant(int nbVotant) {
	this.nbVotant = nbVotant;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public float getNote() {
	return note;
}
public void setNote(float note) {
	this.note = note;
}


}
