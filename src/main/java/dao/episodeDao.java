package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import entities.Episode;
import entities.Saison;
import utils.DBConnect;

public class episodeDao {
	private static Connection connection = DBConnect.getInstance();
	
	public static List<Episode>GetEpisodes(Saison s){
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		List<Episode>le=new ArrayList<>();
		
		// Select Query
		String query = "SELECT * FROM episode WHERE IDSAISON = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1,Integer.toString(s.getId()));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				// We need to get the associated admin
				Episode sa=new Episode();
				sa.setId(rs.getInt(1));
				sa.setNum(rs.getInt(3));
				sa.setDat_diff(rs.getDate(4));
				sa.setNote(rs.getFloat(5));
				sa.setNbVotant(rs.getInt(6));
				sa.setVue(rs.getInt(7));
				sa.setResume(rs.getString(2));
				le.add(sa);
				
			}
			
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		s.setEpisodes(le);
	
		
		return le;}

	public static Episode addVue(Episode ep) {
		// TODO Auto-generated method stub
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			 // Failed to get a connection instance
		}	
	    // Select Query
		String query = "Update episode set NBRVUE=? where ide=? ";
		 try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1,ep.getVue()+1);
			ps.setString(2,Integer.toString(ep.getId()));
			ps.executeUpdate();
			ep.setVue(ep.getVue()+1);
			
			
			
			
			
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			
		}
		return ep;
		
		
	}}
	