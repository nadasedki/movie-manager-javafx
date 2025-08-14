package entities;

import java.sql.Date;
import java.util.List;

public class Saison {
private int id;
private int num;
private Date Date_debut ;
private int note;
private int nbrEpisode;
private int nbrVotant;
private Video sypnosis;
private List<Commentaire>avis;
private List<Episode>episodes;


public Saison(int id, int num, Date date_debut, int note, int nbrEpisode, int nbrVotant, List<Commentaire> avis,
		List<Episode> episodes) {
	super();
	this.id = id;
	this.num = num;
	Date_debut = date_debut;
	this.note = note;
	this.nbrEpisode = nbrEpisode;
	this.nbrVotant = nbrVotant;
	this.avis = avis;
	this.episodes = episodes;
}
public Saison() {
	super();
}
public int getNum() {
	return num;
}
public void setNum(int num) {
	this.num = num;
}
public Date getDate_debut() {
	return Date_debut;
}
public void setDate_debut(Date date) {
	Date_debut = date;
}
public int getNote() {
	return note;
}
public void setNote(int note) {
	this.note = note;
}
public int getNbrEpisode() {
	return nbrEpisode;
}
public void setNbrEpisode(int nbrEpisode) {
	this.nbrEpisode = nbrEpisode;
}
public List<Commentaire> getAvis() {
	return avis;
}
public void setAvis(List<Commentaire> avis) {
	this.avis = avis;
}
public int getNbrVotant() {
	return nbrVotant;
}
public void setNbrVotant(int nbrVotant) {
	this.nbrVotant = nbrVotant;
}
public List<Episode> getEpisodes() {
	return episodes;
}
public void setEpisodes(List<Episode> episodes) {
	this.episodes = episodes;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public Video getSypnosis() {
	return sypnosis;
}
public void setSypnosis(Video sypnosis) {
	this.sypnosis = sypnosis;
}

}
