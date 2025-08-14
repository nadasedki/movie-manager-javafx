package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import entities.Acteur;
import entities.Film;
import entities.Role;
import utils.DBConnect;


public class RoleDao {
	private static Connection connection = DBConnect.getInstance();

	public static Role getRoleMovie(Acteur a, Film s) {
		// TODO Auto-generated method stub
		
		
		
			if (connection == null) {
				System.out.println("Cannont connect to the DB from the AccountDAO !");
				return null; // Failed to get a connection instance
			}	
			
			Role r = new Role();
			
			// Select Query
			String query = "SELECT * FROM role WHERE (idf = ? and ida=?)";
			
			try {
				// create the prepared statement
				PreparedStatement ps = connection.prepareStatement(query);
				ps.setString(1, Integer.toString(s.getId()));
				ps.setString(2,Integer.toString(a.getId()) );
				
				// Process the results
				ResultSet rs = ps.executeQuery();
				
				if (rs.next()) {
					// We need to get the associated admin
					r.setName(rs.getString(2));
					r.setShow(s);
					
					
				}else {
					// No photo was fetched
					return null;
				}
				
			} catch (Exception e) {
				System.out.println("getPhotoById: ");
				e.printStackTrace();
				
			}
			
			return r;
			}
	

}
