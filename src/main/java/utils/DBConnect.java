package utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
	private static Connection connection;
	String url = "jdbc:oracle:thin:@localhost:1521/NEW_PDB";
	 String user = "SMITH";
	    String password = "password";
	/*String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    String user = "HR";
    String password = "hrpass";*/
    private DBConnect() throws SQLException{
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		connection  = DriverManager.getConnection(url, user, password);
	}
	
	

public static Connection getInstance() {
	if (connection == null) {
		try {
			new DBConnect();
		}catch (SQLException e) {
			System.out.println("--"+e.getMessage());
		}
	}
	return connection;
}
}
