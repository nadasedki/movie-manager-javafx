package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;

import entities.Acteur;
import entities.Film;
import entities.Serie;
import projetjava.netflix.LoginUserController;
import utils.DBConnect;

public class ActeurDao {
private static Connection connection = DBConnect.getInstance();


public static List<Acteur> getActeurs(){
	
	Statement stmt = null;
    ResultSet rs = null;
    
	List<Acteur> acts = new ArrayList<>();

    //String SQL = "SELECT FIRST_NAME FROM EMPLOYEES";
    String SQL = "SELECT * FROM Acteur  " ;
    try {
    	
    	stmt = connection.createStatement();
    	
        rs = stmt.executeQuery(SQL);

        while (rs.next()) {

        	String id = rs.getString(1);
        	String pass = rs.getString(2);
            String nom = rs.getString(3);
            String prenom = rs.getString(4);
           
           String email = rs.getString(5);
          
          
            String dates = rs.getString(6);
              
              Date date = null ;
				try {
					date = new SimpleDateFormat("yyyy-MM-DD").parse(dates);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  
		
            Acteur f = new Acteur();
            f.setDate_naissance(date);
            f.setEmail(email);
            f.setNom(nom);
            f.setPrenom(prenom);
            f.setId(Integer.valueOf(id));
            f.setImg(null);
            acts.add(f);
        }
    } catch (SQLException throwables) {
        throwables.printStackTrace();
    }
    return acts;
}
public static List<Acteur> getActeurpref(int idu){
	
	Statement stmt = null;
    ResultSet rs = null;
    
	List<Acteur> acts = new ArrayList<>();

    //String SQL = "SELECT FIRST_NAME FROM EMPLOYEES";
    String SQL = "SELECT * FROM Acteurprf where idu =? " ;
    try {
    	
    	stmt = connection.createStatement();
    	PreparedStatement ps = connection.prepareStatement(SQL);
		ps.setString(1, Integer.toString(idu));
        rs = stmt.executeQuery(SQL);

        while (rs.next()) {

        	String id = rs.getString(1);
        	String pass = rs.getString(2);
            String nom = rs.getString(3);
            String prenom = rs.getString(4);
           
           String email = rs.getString(5);
          
          
            String dates = rs.getString(6);
              
              Date date = null ;
				try {
					date = new SimpleDateFormat("yyyy-MM-DD").parse(dates);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  
		
            Acteur f = new Acteur();
            f.setDate_naissance(date);
            f.setEmail(email);
            f.setId(Integer.valueOf(id));
            f.setImg(null);
            acts.add(f);
        }
    } catch (SQLException throwables) {
        throwables.printStackTrace();
    }
    return acts;
}
	
	public static Acteur getActeurByNomEtPrenom(String Nom,String Prenom) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		Acteur acteur = new Acteur();
		
		// Select Query
		String query = "SELECT * FROM acteur WHERE (noma = ? and prenoma=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Nom);
			ps.setString(2, Prenom);
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getPhotoById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteur;
		}
	public static List<Acteur> getActeurByNom(String Nom) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Acteur> acteurs = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM acteur WHERE (noma = ? )";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Nom);
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Acteur acteur = new Acteur();
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				acteurs.add(acteur);
			}
				
			
			
		} catch (Exception e) {
			System.out.println("getPhotoById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteurs;
		}
	public static List<Acteur> getActeurByPreNom(String PreNom) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Acteur> acteurs = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM acteur WHERE (prenoma = ? )";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, PreNom);
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Acteur acteur = new Acteur();
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				acteurs.add(acteur);
			}
				
			
			
		} catch (Exception e) {
			System.out.println("getPhotoById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteurs;
		}
	public static List<Acteur> getActeurByShow(Serie serie) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Acteur> acteurs = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM acteur JOIN role ON acteur.ida = role.ida WHERE role.ids = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(serie.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Acteur acteur = new Acteur();
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				acteurs.add(acteur);
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteurs;
		
	}
	public static List<Acteur> getActeurByFilm(Film film) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Acteur> acteurs = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM acteur JOIN role ON acteur.ida = role.ida WHERE role.idf = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(film.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Acteur acteur = new Acteur();
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				
				acteurs.add(acteur);
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteurs;
	}
	public static List<Acteur> GetActeurByUser(int id) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Acteur> acteurs = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM acteur JOIN ACTEURPREF ON acteur.ida = ACTEURPREF.ida WHERE ACTEURPREF.idu = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Acteur acteur = new Acteur();
				// We need to get the associated admin
				acteur.setId(rs.getInt(1));
				acteur.setPassword(rs.getString(2));
				acteur.setNom(rs.getString(3));
				acteur.setPrenom(rs.getString(4));
				acteur.setEmail(rs.getString(5));
				acteur.setDate_naissance(rs.getDate(6));
				acteur.setImg(photoDao.getPhotoById(rs.getInt(7)));
				
				acteurs.add(acteur);
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return acteurs;
		
	}

	public static List<Acteur> getActeursp() {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");

		String dateInString = "7-Jun-1995";
		String dateS = "7-Jun-1967";
		Date date = null;
		Date dates = null;
		try {
			dates = formatter.parse(dateS);
			 date = formatter.parse(dateInString);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<Acteur> acts = new ArrayList<>();
		
		Acteur f = new Acteur( );
		//1 , "pass",  "Holland",  "tom", " email@", date
		f.setDate_naissance(date);
		
		f.setEmail(dateS);
		f.setId(1);
		f.setPassword("pass");
		f.setPrenom( "tom");
		f.setNom("Holland");
		
		
		  acts.add(f);
	  
	    return acts;
	

}
	public static boolean addactpref(Acteur f, int id) {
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
	     String sql=" insert into acteurpref (ida,idu) values(?,?) ";
	 	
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
	public static boolean removeactPref(int idu) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return false; // Failed to get a connection instance
		}	
		
		 
		
		// Select Query
		String query = "DELETE FROM acteurPref  WHERE idU  = ?";
		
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
	}
