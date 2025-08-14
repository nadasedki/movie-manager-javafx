package entities;

import java.util.List;

public class Utilisateur extends Adjudicataire {
	private Preference preferences;
	private List<Show>showNotif;

	
	

	public Utilisateur(Preference preferences, List<Show> showNotif) {
		super();
		this.preferences = preferences;
		this.showNotif = showNotif;
	}

	public Utilisateur() {
		super();
	}

	public Utilisateur(Preference preferences) {
		super();
		this.preferences = preferences;
	}

	public Preference getPreferences() {
		return preferences;
	}

	public void setPreferences(Preference preferences) {
		this.preferences = preferences;
	}

	public List<Show> getShowNotif() {
		return showNotif;
	}

	public void setShowNotif(List<Show> showNotif) {
		this.showNotif = showNotif;
	}

}
