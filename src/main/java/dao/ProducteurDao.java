package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import entities.Producteur;
import utils.DBConnect;

public class ProducteurDao {
private static Connection connection = DBConnect.getInstance();
	
	public static Producteur getProducerById(int id) {
		if (connection == null) {
			System.out.println("Cannont connect to the DB from the AccountDAO !");
			return null; // Failed to get a connection instance
		}	
		
		 Producteur pr= new Producteur();
		
		// Select Query
		String query = "SELECT * FROM producteur WHERE idp = ?";
		
		try {
			// create the prepared statement
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, Integer.toString(id));
			
			// Process the results
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				// We need to get the associated admin
				
				pr.setId(id);
				pr.setPassword(rs.getString(2));
				pr.setPrenom(rs.getString(4));
				pr.setNom(rs.getString(3));
				pr.setEmail(rs.getString(5));
				pr.setDate_naissance(rs.getDate(6));
				
				
			}else {
				// No photo was fetched
				return null;
			}
			
		} catch (Exception e) {
			System.out.println("getGenreById: ");
			e.printStackTrace();
			return null;
		}
		
		return pr;
		}

}
