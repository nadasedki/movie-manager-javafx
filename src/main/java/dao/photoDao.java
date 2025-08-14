package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import entities.Photo;
import utils.DBConnect;

public class photoDao {
	private static Connection connection = DBConnect.getInstance();
	
	public static Photo getPhotoById(int id) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		Photo img = new Photo();
		
		// Select Query
		String query = "SELECT * FROM image WHERE idimg = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				img.setPhotoId(id);
				img.setPhotoPath(rs.getString(2));
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getPhotoById: ");
			e.printStackTrace();
			return null;
		}
		
		return img;
		}

}
