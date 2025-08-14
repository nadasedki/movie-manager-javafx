package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import dao.serieDao;
import entities.Acteur;
import entities.Genre;
import entities.Serie;
import projetjava.netflix.LoginUserController;

public class serieService {
	public static boolean addseriepref(List<Serie> s) {
		for (Serie se :s ) {
			serieDao.addSeriePref(LoginUserController.user.getId(), se);
		}
		serieDao.removeSeriePref(LoginUserController.user.getId());
		return true;
		
	}
	
	public static List<Serie> bestSerie() {
		return serieDao.getAllSerie().stream().sorted(Comparator.comparing(Serie::getNote).reversed()).limit(20).collect(Collectors.toList());
	}

	public static List<Serie> getSerieByActor(List<Acteur> actors) {
		if (actors==null)
			return serieDao.getAllSerie();
		else {
			List<Serie>ac=new ArrayList<>();
			for(Acteur a:actors) 
			ac.addAll(serieDao.getSerieByActeur(a));
			return ac;}
		
	}
	public static List<Serie> getSerieByGenre(List<Genre> genres) {
		if (genres==null)
			return serieDao.getAllSerie();
		else {
			List<Serie>ac=new ArrayList<>();
			for(Genre a:genres) 
			ac.addAll(serieDao.getSerieByGenre(a.getName()));
			return ac;}
		
	}
	public static List<Serie>RecomendedMovies(List<Genre> genres,List<Acteur> actors){
		Set<Serie>ac=new HashSet<>();
		ac.addAll(getSerieByGenre(genres));
		ac.addAll(getSerieByActor(actors));
		Collections.shuffle((List<?>) ac);
		return ac.stream().limit(20).collect(Collectors.toList());
	}

	public static List<Serie> filterByGenre(List<Serie> series, String genre) {
		return series.stream()
			    .filter(serie -> serie.getGenre().getName().toLowerCase().equals(genre.toLowerCase()))
			    .collect(Collectors.toList());
	}

	public static List<Serie> filterByYear(List<Serie> series, String year) {
		// TODO Auto-generated method stub
		return series.stream()
			    .filter(serie -> Integer.toString(serie.getAnnee_sortie()).toLowerCase().equals(year.toLowerCase()))
			    .collect(Collectors.toList());
	}
	public static List<Serie> searchList(String searchWords) {

        List<String> searchWordsArray = Arrays.asList(searchWords.trim().split(" "));
        List<Serie>sr=serieDao.getAllSerie();

        return sr.stream().filter(film -> {
            return searchWordsArray.stream().allMatch(word ->
                    film.getNom().toLowerCase().contains(word.toLowerCase()));
        }).collect(Collectors.toList());
    }
	public static List<Serie>RecentlyAdded(){
		return serieDao.getAllSerie().stream()
                .filter(serie -> serie.getAnnee_sortie() ==LocalDate.now().getYear())
                .limit(20)
                .collect(Collectors.toList());}


}
