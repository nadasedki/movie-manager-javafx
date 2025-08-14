package service;

import java.util.ArrayList;
import java.util.List;

import dao.genreDao;
import entities.Genre;
import projetjava.netflix.LoginUserController;

public class GenreService {
	
	
	public static List<Genre> list=new ArrayList<>();
	
	public static List<Genre> getFavGenre(int id) {
		 
		return genreDao.getGenrePrefere(id);
	}
public static void AddFavGenre(List<Genre> list) {
	
		for(Genre g :list) {
			genreDao.addgenrepref(g.getIdGenre(),LoginUserController.user.getId());
		}
		 
	}

public static List<Genre> getAllGenre() {
		
		//return genreDao.getGenreall();
	 List<Genre>  l= new ArrayList<>();
	 l.add(new Genre(1,"A"));
	 l.add(new Genre(1,"F"));
	 l.add(new Genre(1,"P"));
	 l.add(new Genre(1,"O"));
	return l;
	}
}
