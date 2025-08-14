package entities;

import java.util.List;

public class Serie extends Show{
	private List<Saison>lesSaisons;
	private int nbSaison;
	private int nbEpisode;
	
	

	public List<Saison> getLesSaisons() {
		return lesSaisons;
	}



	public void setLesSaisons(List<Saison> lesSaisons) {
		this.lesSaisons = lesSaisons;
	}



	public Serie() {
		super();
	}

	

	



	public int getNbSaison() {
		return nbSaison;
	}



	public void setNbSaison(int nbSaison) {
		this.nbSaison = nbSaison;
	}

	public int getNbEpisode() {
		return nbEpisode;
	}



	public void setNbEpisode(int nbEpisode) {
		this.nbEpisode = nbEpisode;
	}



	@Override
	public String toString() {
		return "Serie [lesSaisons=" + lesSaisons + ", nbSaison=" + nbSaison + ", nbEpisode=" + nbEpisode + ", nbVote="
				 + "]";
	}



	


	
	

}
