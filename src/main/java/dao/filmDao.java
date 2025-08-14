package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import entities.Acteur;
import entities.Film;
import entities.Serie;
import projetjava.netflix.LoginUserController;

import utils.DBConnect;

public class filmDao {

private static Connection connection = DBConnect.getInstance();
public static boolean removefilmPref(int idu) {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return false; // Failed to get a connection instance
	}	
	
	 
	
	// Select Query
	String query = "DELETE FROM filmPref  WHERE idU  = ?";
	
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

public  static List<Film> getAllFilm() {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return null; // Failed to get a connection instance
	}	
	
	 List<Film> films= new ArrayList<>();
	
	// Select Query
	String query = "SELECT * FROM Film ";
	
	try {
		// create the prepared statement
		PreparedStatement ps = connection.prepareStatement(query);
				
		// Process the results
		ResultSet rs = ps.executeQuery();
		
		while (rs.next()) {
			// We need to get the associated admin
			Film fl=new Film();
			fl.setId(rs.getInt(1));
			fl.setNom(rs.getString(2));
			fl.setAnnee_sortie(rs.getInt(3));
			fl.setLangue(rs.getString(4));
			fl.setPays(rs.getString(5));
			fl.setNote(rs.getDouble(6));
			fl.setNbVotant(rs.getInt(7));
			fl.setDuree(rs.getInt(8));
			fl.setPhoto(photoDao.getPhotoById(rs.getInt(9)));
			fl.setSynopsis(videoDao.getVideoById(rs.getInt(10)));
			fl.setGenre(genreDao.getGenreById(rs.getInt(11)));
			fl.setRealisateur(ProducteurDao.getProducerById(rs.getInt(12)));
			fl.setResume(rs.getString(13));
			fl.setVue(rs.getInt(14));
			films.add(fl);
			System.out.println("dao");
			System.out.println(fl);
			
		}
		return films;
		
	} catch (Exception e) {
		System.out.println("getGenreById: ");
		e.printStackTrace();
		return null;
	}
}

	public  static List<Film> getPrefFilm(int id) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Film> films= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM Film JOIN filmpref ON film.idf = filmpref.idf WHERE filmpref.idf = ? ";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			
			ps.setString(1,Integer.toString(id));
			
			System.out.println("hooooooooooooo");
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				// We need to get the associated admin
				Film fl=new Film();
				fl.setId(rs.getInt(1));
				fl.setNom(rs.getString(2));
				fl.setAnnee_sortie(rs.getInt(3));
				fl.setLangue(rs.getString(4));
				fl.setPays(rs.getString(5));
				fl.setNote(rs.getDouble(6));
				fl.setNbVotant(rs.getInt(7));
				fl.setDuree(rs.getInt(8));
				fl.setPhoto(photoDao.getPhotoById(rs.getInt(9)));
				fl.setSynopsis(videoDao.getVideoById(rs.getInt(10)));
				fl.setGenre(genreDao.getGenreById(rs.getInt(11)));
				fl.setRealisateur(ProducteurDao.getProducerById(rs.getInt(12)));
				fl.setResume(rs.getString(13));
				fl.setVue(rs.getInt(14));
				films.add(fl);
				System.out.println("dao");
				System.out.println(fl);
				
			}
			return films;
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
	
	
	}

public  static List<Film> getFilmByActeur(Acteur a) {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return null; // Failed to get a connection instance
	}	
	
	 List<Film> films= new ArrayList<>();
	
	// Select Query
	String query = "SELECT * FROM Film JOIN role ON film.idf = role.idf WHERE role.ida = ?";
	
	try {
		// create the prepared statement
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, Integer.toString(a.getId()));
		
		// Process the results
		ResultSet rs = ps.executeQuery();
		
		while (rs.next()) {
			// We need to get the associated admin
			Film fl=new Film();
			fl.setId(rs.getInt(1));
			fl.setNom(rs.getString(2));
			fl.setAnnee_sortie(rs.getInt(3));
			fl.setLangue(rs.getString(4));
			fl.setPays(rs.getString(5));
			fl.setNote(rs.getDouble(6));
			fl.setNbVotant(rs.getInt(7));
			fl.setDuree(rs.getInt(8));
			fl.setPhoto(photoDao.getPhotoById(rs.getInt(9)));
			fl.setSynopsis(videoDao.getVideoById(rs.getInt(10)));
			fl.setGenre(genreDao.getGenreById(rs.getInt(11)));
			fl.setRealisateur(ProducteurDao.getProducerById(rs.getInt(12)));
			fl.setResume(rs.getString(13));
			fl.setVue(rs.getInt(14));
			films.add(fl);
			
		}
		
	} catch (Exception e) {
		System.out.println("getGenreById: ");
		e.printStackTrace();
		return null;
	}
	
	return films;
	}
public  static List<Film> getFilmByGenre(String g) {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return null; // Failed to get a connection instance
	}	
	
	 List<Film> films= new ArrayList<>();
	
	// Select Query
	String query = "SELECT * FROM Film  WHERE idg = ?";
	
	try {
		// create the prepared statement
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1,Integer.toString(genreDao.getGenre(g).getIdGenre()));
		
		// Process the results
		ResultSet rs = ps.executeQuery();
		
		while (rs.next()) {
			// We need to get the associated admin
			Film fl=new Film();
			fl.setId(rs.getInt(1));
			fl.setNom(rs.getString(2));
			fl.setAnnee_sortie(rs.getInt(3));
			fl.setLangue(rs.getString(4));
			fl.setPays(rs.getString(5));
			fl.setNote(rs.getDouble(6));
			fl.setNbVotant(rs.getInt(7));
			fl.setDuree(rs.getInt(8));
			fl.setPhoto(photoDao.getPhotoById(rs.getInt(9)));
			fl.setSynopsis(videoDao.getVideoById(rs.getInt(10)));
			fl.setGenre(genreDao.getGenreById(rs.getInt(11)));
			fl.setRealisateur(ProducteurDao.getProducerById(rs.getInt(12)));
			fl.setResume(rs.getString(13));
			fl.setVue(rs.getInt(14));
			films.add(fl);
			
		}
		
	} catch (Exception e) {
		System.out.println("getGenreById: ");
		e.printStackTrace();
		return null;
	}
	
	return films;
	}
public  static List<Film> getFilmByAns(int annee) {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return null; // Failed to get a connection instance
	}	
	
	 List<Film> films= new ArrayList<>();
	
	// Select Query
	String query = "SELECT * FROM Film  WHERE annsortie = ?";
	
	try {
		// create the prepared statement
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, Integer.toString(annee));
		
		// Process the results
		ResultSet rs = ps.executeQuery();
		
		while (rs.next()) {
			// We need to get the associated admin
			Film fl=new Film();
			fl.setId(rs.getInt(1));
			fl.setNom(rs.getString(2));
			fl.setAnnee_sortie(rs.getInt(3));
			fl.setLangue(rs.getString(4));
			fl.setPays(rs.getString(5));
			fl.setNote(rs.getDouble(6));
			fl.setNbVotant(rs.getInt(7));
			fl.setDuree(rs.getInt(8));
			fl.setPhoto(photoDao.getPhotoById(rs.getInt(9)));
			fl.setSynopsis(videoDao.getVideoById(rs.getInt(10)));
			fl.setGenre(genreDao.getGenreById(rs.getInt(11)));
			fl.setRealisateur(ProducteurDao.getProducerById(rs.getInt(12)));
			fl.setResume(rs.getString(13));
			fl.setVue(rs.getInt(14));
			films.add(fl);
			
		}
		
	} catch (Exception e) {
		System.out.println("getGenreById: ");
		e.printStackTrace();
		return null;
	}
	
	return films;
	}

public static Film UpdateFilm(Film film) {
	// TODO Auto-generated method stub
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		 // Failed to get a connection instance
	}	
    // Select Query
	String query = "Update film set NBRVUE=? where idf=? ";
	 try {
		// create the prepared statement
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1,film.getVue()+1);
		ps.setString(2,Integer.toString(film.getId()));
		ps.executeUpdate();
		film.setVue(film.getVue()+1);
		
		
		
		
		
		
	} catch (Exception e) {
		System.out.println("getGenreById: ");
		e.printStackTrace();
		
	}
	return film;
	
}

public static boolean addfilmfav(Film f) {
	if (connection == null) {
		System.out.println("Cannont connect to the DB from the AccountDAO !");
		return false; // Failed to get a connection instance
	}	
	PreparedStatement pstmt = null;
    ResultSet rs = null; 
    	 
/*);
CREATE TABLE FilmPref (
    idFP NUMBER generated always as Identity (Start with 1 increment by 1 ) NOT NULL ,
    idU varchar(50) NOT NULL,
    idF varchar(50) NOT NULL,
    PRIMARY KEY (idFP),
    FOREIGN KEY (idU) REFERENCES Utilisateur(idU),
    FOREIGN KEY (idF) REFERENCES Film(idF)
);*/try {
     String sql=" insert into Filmpref (idf,idu) values(?,?) ";
 	
 	pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
 	//String id ;private   String password;private  String nom ;	private  String email ;private  Date date_naissance ;
 	pstmt.setString(1,String.valueOf(f.getId()));
 	pstmt.setString(2, String.valueOf(LoginUserController.user.getId()));
 	;

 	pstmt.executeUpdate();
 	
    
 	rs = pstmt.getGeneratedKeys();
     
    
 
 	
 }catch(SQLException ex) {
     System.out.println(ex.getMessage());
     return false;
 }

 
	



    	 return true;
}

}