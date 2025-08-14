package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;

import entities.Acteur;
import entities.Genre;
import projetjava.netflix.LoginUserController;
import utils.DBConnect;

public class genreDao {
private static Connection connection = DBConnect.getInstance();
	
	public static Genre getGenreById(int id) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 Genre gr=new Genre();
		
		// Select Query
		String query = "SELECT * FROM genre WHERE idg = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				gr.setIdGenre(id);
				gr.setName(rs.getString(2));
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return gr;
		}
	public static Genre getGenre(String G) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 Genre gr=new Genre();
		
		// Select Query
		String query = "SELECT * FROM genre WHERE genre = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,G);
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				gr.setIdGenre(rs.getInt(1));
				gr.setName(rs.getString(2));
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return gr;
		}
	public static List<Genre> getGenrePrefere(int id ) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Genre>grs=new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM genre JOIN genrepref ON genre.idg = genrepref.idg WHERE genrepref.idu = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				// We need to get the associated admin
				Genre gr=new Genre();
				gr.setIdGenre(rs.getInt(1));
				gr.setName(rs.getString(2));
				grs.add(gr);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return grs;
		}
	public static List<Genre> getGenreall( ) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Genre>grs=new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM genre ";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				// We need to get the associated admin
				Genre gr=new Genre();
				gr.setIdGenre(rs.getInt(1));
				gr.setName(rs.getString(2));
				grs.add(gr);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return grs;
		}
	
	public static boolean removegenrePref(int idu) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return false; // Failed to get a connection instance
		}	
		
		 
		
		// Select Query
		String query = "DELETE FROM genrePref  WHERE idU  = ?";
		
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
	public static boolean addgenrepref(int idg, int id) {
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
	     String sql=" insert into genrepref (idg,idu) values(?,?) ";
	 	
	 	pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
	 	//String id ;private   String password;private  String nom ;	private  String email ;private  Date date_naissance ;
	 	pstmt.setString(1,String.valueOf(idg));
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
