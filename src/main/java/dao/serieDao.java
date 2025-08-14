package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import entities.Acteur;
import entities.Episode;
import entities.Photo;
import entities.Producteur;
import entities.Saison;
import entities.Serie;
import utils.DBConnect;

public class serieDao {
	private static Connection connection = DBConnect.getInstance();
////////////////////////:
	public static List<Serie> gettSerie() {
		List<Serie> boo = new ArrayList<>();
		Serie film = new Serie();
		film.setNom("Pulp Fiction");
		film.setId(0);
		film.setNote(8);
		film.setNbVotant(3000);
		film.setNbSaison(5);
		film.setNbEpisode(60);
		Photo photo = new Photo();
		photo.setPhotoId(1);
		photo.setPhotoPath("/Users/eyana/Dropbox/PC/Downloads/images.jpg");
		film.setPhoto(photo);
		Producteur p = new Producteur();
		
		film.setRealisateur(p);
		
				List<Episode>le=new ArrayList<>();
		Episode s=new Episode();
		s.setNum(20000);
		s.setId(1);
		s.setNote(8);
		s.setNbVotant(20000);
		s.setVue(500000);
		List<Saison>ls=new ArrayList<>();
		Saison sa=new Saison();
		sa.setNum(9);
		sa.setId(1);
		sa.setNote(8);
		sa.setNbrVotant(20000);
		sa.setNbrEpisode(5);
		sa.setEpisodes(le);
		film.setLesSaisons(ls);
		//film.setAvis(Commentdao.findcmnts(film.getId()));
		
		//film.setSaisons(Saisondao.lesSaisons());
		boo.add(film);
		
		return boo;
	}
	
	////////////////////::
	public static List<Serie> getSeriePref(int idu) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Serie> series= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM Serie JOIN SeriePref  ON Serie.idS  = SeriePref.idS  WHERE SeriePref.idU  = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				// We need to get the associated admin
				Serie sr=new Serie();
				sr.setId(rs.getInt(1));
				sr.setNom(rs.getString(2));
				sr.setAnnee_sortie(rs.getInt(3));
				sr.setLangue(rs.getString(4));
				sr.setPays(rs.getString(5));
				sr.setNote(rs.getDouble(6));
				sr.setNbVotant(rs.getInt(7));
				sr.setNbSaison(rs.getInt(8));
				sr.setNbEpisode(rs.getInt(9));
				sr.setPhoto(photoDao.getPhotoById(rs.getInt(10)));
				sr.setSynopsis(videoDao.getVideoById(rs.getInt(11)));
				sr.setGenre(genreDao.getGenreById(rs.getInt(12)));
				sr.setRealisateur(ProducteurDao.getProducerById(rs.getInt(13)));
				
				series.add(sr);
				
			}
			
		} catch (Exception e) {
			System.out.println("getSeriePref: ");
			e.printStackTrace();
			return null;
		}
		
		return series;
	}
	public static boolean removeSeriePref(int idu) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return false; // Failed to get a connection instance
		}	
		
		 List<Serie> series= new ArrayList<>();
		
		// Select Query
		String query = "DELETE FROM SeriePref  WHERE idU  = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				
				return true;
			}
			
		} catch (Exception e) {
			System.out.println("getSeriePref: ");
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
	public static boolean addSeriePref(int idu,Serie s) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return false; // Failed to get a connection instance
		}	
		
		/*CREATE TABLE SeriePref (
    idSP NUMBER generated always as Identity (Start with 1 increment by 1 ) NOT NULL ,
    idU varchar(50) NOT NULL,
    idS varchar(50) NOT NULL,
    PRIMARY KEY (idSP),
    FOREIGN KEY (idU) REFERENCES Utilisateur(idU),
    FOREIGN KEY (idS) REFERENCES Serie(idS)
);*/
		
		// Select Query
		String query = "INSERT INTO SeriePref (ids, idu) VALUES (?,?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,String.valueOf(s.getId()));
			ps.setString(2, String.valueOf(idu));
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			
			
		} catch (Exception e) {
			System.out.println("getSeriePref: ");
			e.printStackTrace();
			return false;
		}
		
		
		
		return true;
	}
//////////////////////
	public static List<Serie> getAllSerie() {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Serie> series= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM Serie";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				// We need to get the associated admin
				Serie sr=new Serie();
				sr.setId(rs.getInt(1));
				sr.setNom(rs.getString(2));
				sr.setAnnee_sortie(rs.getInt(3));
				sr.setLangue(rs.getString(4));
				sr.setPays(rs.getString(5));
				sr.setNote(rs.getDouble(6));
				sr.setNbVotant(rs.getInt(7));
				sr.setNbSaison(rs.getInt(8));
				sr.setNbEpisode(rs.getInt(9));
				sr.setPhoto(photoDao.getPhotoById(rs.getInt(10)));
				sr.setSynopsis(videoDao.getVideoById(rs.getInt(11)));
				sr.setGenre(genreDao.getGenreById(rs.getInt(12)));
				sr.setRealisateur(ProducteurDao.getProducerById(rs.getInt(13)));
				
				series.add(sr);
				
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return series;
	}
	public static List<Serie> getSerieByActeur(Acteur a) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Serie> series= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM serie JOIN role ON serie.ids = role.ids WHERE role.ida = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(a.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			
			while (rs.next()) {
				// We need to get the associated admin
				Serie sr=new Serie();
				sr.setId(rs.getInt(1));
				sr.setNom(rs.getString(2));
				sr.setAnnee_sortie(rs.getInt(3));
				sr.setLangue(rs.getString(4));
				sr.setPays(rs.getString(5));
				sr.setNote(rs.getDouble(6));
				sr.setNbVotant(rs.getInt(7));
				sr.setNbSaison(rs.getInt(8));
				sr.setNbEpisode(rs.getInt(9));
				sr.setPhoto(photoDao.getPhotoById(rs.getInt(10)));
				sr.setSynopsis(videoDao.getVideoById(rs.getInt(11)));
				sr.setGenre(genreDao.getGenreById(rs.getInt(12)));
				sr.setRealisateur(ProducteurDao.getProducerById(rs.getInt(13)));
				
				series.add(sr);
				
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return series;
	}
	

	public static List<Serie> getSerieByGenre(String name) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Serie> series= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM series  WHERE idg = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(genreDao.getGenre(name).getIdGenre()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				// We need to get the associated admin
				Serie sr=new Serie();
				sr.setId(rs.getInt(1));
				sr.setNom(rs.getString(2));
				sr.setAnnee_sortie(rs.getInt(3));
				sr.setLangue(rs.getString(4));
				sr.setPays(rs.getString(5));
				sr.setNote(rs.getDouble(6));
				sr.setNbVotant(rs.getInt(7));
				sr.setNbSaison(rs.getInt(8));
				sr.setNbEpisode(rs.getInt(9));
				sr.setPhoto(photoDao.getPhotoById(rs.getInt(10)));
				sr.setSynopsis(videoDao.getVideoById(rs.getInt(11)));
				sr.setGenre(genreDao.getGenreById(rs.getInt(12)));
				sr.setRealisateur(ProducteurDao.getProducerById(rs.getInt(13)));
				
				series.add(sr);
				
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return series;
		
		
	}}



