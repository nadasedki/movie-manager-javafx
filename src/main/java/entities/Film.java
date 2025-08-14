package entities;



public class Film extends Show {
	private String resume;
	private int Duree;
	private int vue;
	
	

	public Film(String resume, int duree, int vue) {
		super();
		this.resume = resume;
		Duree = duree;
		this.vue = vue;
		
		
		
	}
	public Film() {
		super();
	}
	public String getResume() {
		return resume;
	}
	public void setResume(String resume) {
		this.resume = resume;
	}
	public int getDuree() {
		return Duree;
	}
	public void setDuree(int duree) {
		Duree = duree;
	}
	public int getVue() {
		return vue;
	}
	public void setVue(int vue) {
		this.vue = vue;
	}
	
	}
	
	
	

