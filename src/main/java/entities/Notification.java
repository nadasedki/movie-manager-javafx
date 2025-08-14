package entities;

public class Notification {
	private String nomSerie;
	private int numSaison;
private Episode epi;
private int numepi;
	public Notification(String nomSerie, int numSaison, Episode epi, int numepi) {
	super();
	this.nomSerie = nomSerie;
	this.numSaison = numSaison;
	this.epi = epi;
	this.numepi = numepi;
}
	
	
	public String getNomSerie() {
		return nomSerie;
	}
	public void setNomSerie(String nomSerie) {
		this.nomSerie = nomSerie;
	}
	public int getNumSaison() {
		return numSaison;
	}
	public void setNumSaison(int numSaison) {
		this.numSaison = numSaison;
	}
	
	public int getNumepi() {
		return numepi;
	}
	public void setNumepi(int numepi) {
		this.numepi = numepi;
	}
	public Episode getEpi() {
		return epi;
	}
	public void setEpi(Episode epi) {
		this.epi = epi;
	}
}
