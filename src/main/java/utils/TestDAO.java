package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat; 

import entities.Adjudicataire;



public class TestDAO {
	// Connection
		private static Connection conn = DBConnect.getInstance();
				        
		
		public static List<Adjudicataire> findAll(){
				
				Statement stmt = null;
			    ResultSet rs = null;
			    
				List<Adjudicataire> utilisateurs = new ArrayList<>();

		        //String SQL = "SELECT FIRST_NAME FROM EMPLOYEES";
		        String SQL = "SELECT * FROM acteur";
		        try {
		        	stmt = conn.createStatement();
		            rs = stmt.executeQuery(SQL);

		            while (rs.next()) {
		//int id;String nom,prenom,email,date;
		            	int id = rs.getInt(1);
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
		                Adjudicataire a = new Adjudicataire(id, pass, nom,prenom,email,date);
		                utilisateurs.add(a);
		            }
		        } catch (SQLException throwables) {
		            throwables.printStackTrace();
		        }
		        return utilisateurs;
			}
		}


