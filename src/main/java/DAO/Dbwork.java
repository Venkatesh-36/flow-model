package DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Message;
public class Dbwork {
	Connection con = DbConnection.getInstance().getConnection();
	PreparedStatement ps;
	public List<Message>  getData() {
		String query = "Select * from msg";
		List<Message> msg = new ArrayList<>();
		try {
			ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
   	        while (rs.next()) {
   	        	String message = rs.getString("msg");
   	        	Message m = new Message(message);
   	        	msg.add(m);
   	        }
			return msg;
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return null;	
	}
	public boolean setData(Message m){
		String query = "INSERT INTO msg(msg) VALUES(?)";
		try {
			ps = con.prepareStatement(query);
			ps.setString(1,m.msg);
			ps.executeUpdate();
			return true;
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}