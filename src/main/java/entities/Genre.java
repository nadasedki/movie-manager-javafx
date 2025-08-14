package entities;

public class Genre {
	private int idGenre;
	private String name ;
	
	
	public Genre(int idGenre, String name) {
		super();
		this.idGenre = idGenre;
		this.name = name;
	}
	public Genre() {
		// TODO Auto-generated constructor stub
	}
	public int getIdGenre() {
		return idGenre;
	}
	public void setIdGenre(int id) {
		this.idGenre = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String string) {
		this.name = string;
	}
}
