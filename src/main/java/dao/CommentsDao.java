package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entities.Commentaire;
import entities.Episode;
import entities.Film;
import entities.Saison;
import entities.Serie;
import entities.Utilisateur;
import utils.DBConnect;

public class CommentsDao {
	private static Connection connection = DBConnect.getInstance();

	public static void deletemovie(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "delete COMMENTAIREFILM  where IDCF=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(cmt.getIdCommentaire()));
			ps.executeUpdate();	
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void deleteepisode(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "delete COMMENTAIREEPISODE  where IDCE=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(cmt.getIdCommentaire()));
			ps.executeUpdate();				
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void deletesaison(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "delete COMMENTAIRESAISON  where IDCSAISON=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(cmt.getIdCommentaire()));
			ps.executeUpdate();				
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
		
	}}

	public static void deleteserie(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "delete COMMENTAIRESERIE  where IDCS=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(cmt.getIdCommentaire()));
			ps.executeUpdate();				
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();}
		
	}

	public static void updatemovie(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "Update COMMENTAIREFILM set Comm=? where idcf=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(4,cmt.getText());
			
			ps.executeUpdate();
			
			
			
			
			
			
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
		
	}

	public static void updateepisode(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "Update COMMENTAIREEPISODE set Comm=? where IDCE=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(3,cmt.getText());
			
			ps.executeUpdate();			
	
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
	}

	public static void updatesaison(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "Update COMMENTAIRESAISON set Comm=? where IDCSAISON=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(4,cmt.getText());
			
			ps.executeUpdate();			
	
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void updateserie(Commentaire cmt) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "Update COMMENTAIRESERIE set Comm=? where IDCS=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(4,cmt.getText());
			
			ps.executeUpdate();			
	
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void addserie(Commentaire c, Serie serie) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "INSERT INTO COMMENTAIRESERIE (IDU, IDS,COMM) VALUES (?, ?,?) ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			ps.setInt(3, serie.getId());
			ps.setInt(2, c.getUser().getId());
			ps.setString(4, c.getText());
			ps.executeUpdate();

		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void addsaison(Commentaire c, Saison s) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "INSERT INTO COMMENTAIRESAISON (IDSAISON, IDU,COMM) VALUES (?, ?,?) ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			ps.setInt(2, s.getId());
			ps.setInt(3, c.getUser().getId());
			ps.setString(4, c.getText());
			ps.executeUpdate();
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void addepisode(Commentaire c, Episode ep) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "INSERT INTO COMMENTAIREEPISODE ( IDU,COMM,IDE) VALUES (?, ?,?) ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			ps.setInt(4, ep.getId());
			ps.setInt(2, c.getUser().getId());
			ps.setString(3, c.getText());
			ps.executeUpdate();			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
	}

	public static void addmovie(Commentaire c, Film film) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "INSERT INTO COMMENTAIREFILM (IDF, IDU,COMM) VALUES (?, ?,?) ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			ps.setInt(2, film.getId());
			ps.setInt(3, c.getUser().getId());
			ps.setString(4, c.getText());
			ps.executeUpdate();
	
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		
		
	}

	public static List<Commentaire> getmovie(Utilisateur user, Film film) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIREFILM WHERE (idu = ? and idf=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(film.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
		
		// TODO Auto-generated method stub
		
	}

	public static List<Commentaire> getepisode(Utilisateur user, Episode ep) {
		
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIREEPISODE WHERE (idu = ? and ide=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(ep.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(3));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
		
	}

	public static List<Commentaire> getsaison(Utilisateur user, Saison s) {
		
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIRESAISON WHERE (idu = ? and idsaison=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(s.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
		
		
	}

	public static List<Commentaire> getserie(Utilisateur user, Serie serie) {
		
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIRESERIE WHERE (idu = ? and ids=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(serie.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
		
	}

	public static List<Commentaire> getothermovie(Utilisateur user, Film film) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIREFILM WHERE (idu <>? and idf=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(film.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
				
	}

	public static List<Commentaire> getotherepisode(Utilisateur user, Episode ep) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIREEPISODE WHERE (idu <>? and ide=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(ep.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(3));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
		
	}

	public static List<Commentaire> getothersaison(Utilisateur user, Saison s) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIRESAISON WHERE (idu <> ? and idsaison=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(s.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
	}

	public static List<Commentaire> getotherserie(Utilisateur user, Serie serie) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Commentaire> comm = new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM COMMENTAIRESERIE WHERE (idu <>? and ids=?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(user.getId()));
			ps.setString(2, Integer.toString(serie.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Commentaire commentaire = new Commentaire();
				// We need to get the associated admin
				
				commentaire.setIdCommentaire(rs.getInt(0));
				commentaire.setUser(user);
				commentaire.setText(rs.getString(4));
				comm.add(commentaire);
			
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return comm;
	}

}
