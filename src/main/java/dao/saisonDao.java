package dao;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import entities.Saison;
import entities.Serie;
import utils.DBConnect;

public class saisonDao {
	private static Connection connection = DBConnect.getInstance();
	
	public static List<Saison> getSaisonByShow(Serie s){
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 List<Saison> saisons= new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM saison WHERE ids = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(s.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				// We need to get the associated admin
				Saison sa=new Saison();
				sa.setId(rs.getInt(1));
				sa.setNum(rs.getInt(2));
				sa.setDate_debut(rs.getDate(3));
				sa.setSypnosis(videoDao.getVideoById(rs.getInt(5)));
				sa.setNbrVotant(rs.getInt(6));
				sa.setNote(rs.getInt(7));
				sa.setNbrEpisode(rs.getInt(8));
				
				saisons.add(sa);
				
			}
			
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		s.setLesSaisons(saisons);
		return saisons;
		
		
	}
	public static Saison getSaisonByShowetNum(Serie s,int num){
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		Saison sa=new Saison();
		
		// Select Query
		String query = "SELECT * FROM saison WHERE (ids = ? and num =?)";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(s.getId()));
			ps.setString(2,Integer.toString(num));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				sa.setId(rs.getInt(1));
				sa.setNum(rs.getInt(2));
				sa.setDate_debut(rs.getDate(3));
				sa.setSypnosis(videoDao.getVideoById(rs.getInt(5)));
				sa.setNbrVotant(rs.getInt(6));
				sa.setNote(rs.getInt(7));
				sa.setNbrEpisode(rs.getInt(8));
				
				
				
			}
			
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return sa;
		
		
	}

}
