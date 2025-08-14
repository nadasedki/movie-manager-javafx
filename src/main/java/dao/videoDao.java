package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import entities.Video;
import utils.DBConnect;

public class videoDao {
private static Connection connection = DBConnect.getInstance();
	
	public static Video getVideoById(int id) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 Video vd = new Video();
		
		// Select Query
		String query = "SELECT * FROM video WHERE idv = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				vd.setVideoId(id);
				vd.setVideoPath(rs.getString(2));
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getVideoById: ");
			e.printStackTrace();
			return null;
		}
		
		return vd;
		}

}
