package service;

import java.util.List;
import java.util.ArrayList;
import dao.CommentsDao;
import entities.Commentaire;
import entities.Utilisateur;
import projetjava.netflix.CommentsController;
import projetjava.netflix.SeasonUserController;
import projetjava.netflix.ShowUserController;
import projetjava.netflix.episodeUserController;
import projetjava.netflix.movieUserController;

public class CommentaireService {

	public static void DeleteComment(Commentaire cmt) {
		if (CommentsController.Movie==true) {
			CommentsDao.deletemovie(cmt);
			
		}
		if (CommentsController.Episode==true) {
			CommentsDao.deleteepisode(cmt);
			
		}
		if (CommentsController.Saison==true) {
			CommentsDao.deletesaison(cmt);
			
		}
		if (CommentsController.Serie==true) {
			CommentsDao.deleteserie(cmt);
			
		}
		
		
	}

	public static void SaveComment(Commentaire cmt) {
		if (CommentsController.Movie==true) {
			CommentsDao.updatemovie(cmt);
			
		}
		if (CommentsController.Episode==true) {
			CommentsDao.updateepisode(cmt);
			
		}
		if (CommentsController.Saison==true) {
			CommentsDao.updatesaison(cmt);
			
		}
		if (CommentsController.Serie==true) {
			CommentsDao.updateserie(cmt);
			
		}
		
	}

	public static void SaveNewComment(Commentaire c) {
		// TODO Auto-generated method stub
		if (CommentsController.Movie==true) {
			CommentsDao.addmovie(c,movieUserController.film);
			
		}
		if (CommentsController.Episode==true) {
			CommentsDao.addepisode(c,episodeUserController.ep);
			
		}
		if (CommentsController.Saison==true) {
			CommentsDao.addsaison(c,SeasonUserController.s);
			
		}
		if (CommentsController.Serie==true) {
			CommentsDao.addserie(c,ShowUserController.serie);
			
		}
		
	}

	public static List<Commentaire> MyComments(Utilisateur user) {
		// TODO Auto-generated method stub
		List<Commentaire>lc=new ArrayList<>();
		if (CommentsController.Movie==true) {
			lc=CommentsDao.getmovie(user,movieUserController.film);
			
		}
		if (CommentsController.Episode==true) {
			lc=CommentsDao.getepisode(user,episodeUserController.ep);
			
		}
		if (CommentsController.Saison==true) {
			lc=CommentsDao.getsaison(user,SeasonUserController.s);
			
		}
		if (CommentsController.Serie==true) {
			lc=CommentsDao.getserie(user,ShowUserController.serie);
			
		}
		return lc;
	}

	public static List<Commentaire> OtherComments(Utilisateur user) {
		// TODO Auto-generated method stub
		List<Commentaire>lc=new ArrayList<>();
		if (CommentsController.Movie==true) {
			lc=CommentsDao.getothermovie(user,movieUserController.film);
			
		}
		if (CommentsController.Episode==true) {
			lc=CommentsDao.getotherepisode(user,episodeUserController.ep);
			
		}
		if (CommentsController.Saison==true) {
			lc=CommentsDao.getothersaison(user,SeasonUserController.s);
			
		}
		if (CommentsController.Serie==true) {
			lc=CommentsDao.getotherserie(user,ShowUserController.serie);
			
		}
		return lc;
		
	}

}
