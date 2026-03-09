package DAO;
import java.sql.Connection;
import java.sql.DriverManager;
public class DbConnection {
	static Connection con;
	private static DbConnection db;
	private DbConnection() {
	}
	public static DbConnection getInstance() {
		if(con == null) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/msg","root","Venkatesh.11");
			}
			catch(Exception e) {
				throw new RuntimeException(e);
			}
		}
		if(db == null) {
			db = new DbConnection();
		}
		return db;
	}
	public Connection getConnection() {
		return con;
	}
}