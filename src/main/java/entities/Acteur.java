package entities;

import java.util.List;

public class Acteur extends Adjudicataire {
	private List<Role>shows;
	private Photo img;
	public Photo getImg() {
		return img;
	}
	public void setImg(Photo img) {
		this.img = img;
	}
	public List<Role> getShows() {
		return shows;
	}
	public void setShows(List<Role> shows) {
		this.shows = shows;
	}

}
