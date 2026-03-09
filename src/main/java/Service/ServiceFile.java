package Service;
import java.util.ArrayList;
import java.util.List;
import DAO.Dbwork;
import Model.Message;
public class ServiceFile {
	public List<Message> getData(){
		Dbwork db = new Dbwork();
		List<Message> msg = new ArrayList<>();
		msg = db.getData();
		return msg;
	}
	public boolean setdata(String msg) {
		Dbwork db = new Dbwork();
		Message m = new Message(msg);
		return db.setData(m);
	}
}