package service;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

import dao.filmDao;
import entities.Acteur;
import entities.Film;
import entities.Genre;
import projetjava.netflix.LoginUserController;

public class filmService {
	
	public static void filmfavadd(List<Film> f) {
		filmDao.removefilmPref(LoginUserController.user.getId());
		for(Film fi :f) {
			filmDao.addfilmfav(fi);
		}
		
		
	}
	
	
	public static List<Film> bestFilm(){
	return filmDao.getAllFilm().stream().sorted(Comparator.comparing(Film::getNote).reversed()).collect(Collectors.toList());}

	public static List<Film> getFilmByActor(List<Acteur> actors) {
		if (actors.isEmpty()) {
			return filmDao.getAllFilm();
			}
			
		else {
			List<Film>ac=new ArrayList<>();
			for(Acteur a:actors) 
			
				ac.addAll(filmDao.getFilmByActeur(a));
			System.out.println("jiijiiijiiilppp");
			System.out.println(ac);
			return ac;
			
			}
		
	}
	public static List<Film> getFilmByGenre(List<Genre> genres) {
		if (genres==null)
			return filmDao.getAllFilm();
		else {
			List<Film>ac=new ArrayList<>();
			for(Genre a:genres) 
			ac.addAll(filmDao.getFilmByGenre(a.getName()));
			return ac;}
		
	}
	public static List<Film>RecomendedMovies(List<Genre> genres,List<Acteur> actors){
		Set<Film>ac=new HashSet<>();
		ac.addAll(getFilmByGenre(genres));
		ac.addAll(getFilmByActor(actors));
		Collections.shuffle((List<?>) ac);
		return ac.stream().limit(20).collect(Collectors.toList());
	}

	public static List<Film> filterByGenre(List<Film> movies, String genre) {
		
		 return movies.stream()
		    .filter(film -> film.getGenre().getName().toLowerCase().equals(genre.toLowerCase()))
		    .collect(Collectors.toList());
		
		
	}

	public static List<Film> filterByYear(List<Film> movies, String year) {
		// TODO Auto-generated method stub
		return movies.stream()
			    .filter(film -> Integer.toString(film.getAnnee_sortie()).toLowerCase().equals(year.toLowerCase()))
			    .collect(Collectors.toList());
	}
	public static List<Film> searchList(String searchWords) {

	        List<String> searchWordsArray = Arrays.asList(searchWords.trim().split(" "));
	        List<Film>fl=filmDao.getAllFilm();

	        return fl.stream().filter(film -> {
	            return searchWordsArray.stream().allMatch(word ->
	                    film.getNom().toLowerCase().contains(word.toLowerCase()));
	        }).collect(Collectors.toList());
	    }
	public static List<Film>RecentlyAdded(){
		return filmDao.getAllFilm().stream()
                .filter(movie -> movie.getAnnee_sortie() ==LocalDate.now().getYear())
                .limit(20)
                .collect(Collectors.toList());}

	public static void AddVue(Film film) {
		filmDao.UpdateFilm(film);
		
	}

	

	
}
