package service;

import java.util.List;
import java.util.ArrayList;

import dao.ActeurDao;
import dao.RoleDao;

import entities.Acteur;
import entities.Film;
import entities.Role;
import entities.Serie;
import projetjava.netflix.LoginUserController;

public class ActeurService {
	
	public static  List<Acteur>ActeurPref = new ArrayList<>();
	
	 public static boolean AddprefAct() {
		 ActeurDao.removeactPref(LoginUserController.user.getId());
			
				 for (Acteur i :ActeurPref) {
					  ActeurDao.addactpref(i,LoginUserController.user.getId());
					 
				 }
				 ActeurPref.clear();
				
				return true;
					
					
				
				
			 
		 }
	public static List<Acteur> getActorByNomEtPreNom(String selectedText, String selectedText2) {
		List<Acteur>ac=new ArrayList<>();
		ac.add(ActeurDao.getActeurByNomEtPrenom(selectedText, selectedText2));
		return ac ;
		 
	}

	public static List<Acteur> getActorByNom(String selectedText) {
	
		return ActeurDao.getActeurByNom(selectedText);
	}

	public static List<Acteur> getActorByPreNom(String selectedText) {
		// TODO Auto-generated method stub
		return ActeurDao.getActeurByPreNom(selectedText);
	}

	public static List<Acteur> getFavActor(int id) {
		
		return ActeurDao.GetActeurByUser(id);
	}

	public static String getroleActeur(Acteur a,Film s) {
		Role r=RoleDao.getRoleMovie(a,s);
		System.out.println(a);
		System.out.println(s);
		
		return r.getName();
		
	}

	public static List<Acteur> getActorsByShow(Serie serie) {
		
		return ActeurDao.getActeurByShow(serie);
	}

	public static List<Acteur> getActorsByMovie(Film film) {
		// TODO Auto-generated method stub
		return  ActeurDao.getActeurByFilm(film);
	}
	
	

}
