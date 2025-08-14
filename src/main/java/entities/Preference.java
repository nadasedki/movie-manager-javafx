package entities;

import java.util.List;

public class Preference {
	private List<Acteur>acteurPrefere;
	private List<Show>showPrefere;
	private List<Genrename>genrePrefere;
	
	public Preference(List<Acteur> acteurPrefere, List<Show> showPrefere, List<Genrename> genrePrefere) {
		super();
		this.acteurPrefere = acteurPrefere;
		this.showPrefere = showPrefere;
		this.genrePrefere = genrePrefere;
	}
	public Preference() {
		super();
	}
	public List<Acteur> getActeurPrefere() {
		return acteurPrefere;
	}
	public void setActeurPrefere(List<Acteur> acteurPrefere) {
		this.acteurPrefere = acteurPrefere;
	}
	public List<Show> getShowPrefere() {
		return showPrefere;
	}
	public void setShowPrefere(List<Show> showPrefere) {
		this.showPrefere = showPrefere;
	}
	public List<Genrename> getGenrePrefere() {
		return genrePrefere;
	}
	public void setGenrePrefere(List<Genrename> genrePrefere) {
		this.genrePrefere = genrePrefere;
	}
	
	
}
