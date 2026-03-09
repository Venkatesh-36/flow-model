package Controller;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import Model.Message;
import Service.ServiceFile;
@WebServlet("/ModelServlet")
public class ModelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public ModelServlet() {
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("application/json");
		 response.setCharacterEncoding("UTF-8");
		 ObjectMapper mapper = new ObjectMapper();
		 List<Message> msg = new ArrayList<>();
		 ServiceFile serv = new ServiceFile();
		 msg = serv.getData();
		 if(msg != null) {
			 String json = mapper.writeValueAsString(msg);
			 response.getWriter().write(json);
		 }
		 else {
			 String json = mapper.writeValueAsString("Operation failed.");
			 response.getWriter().write(json);
		 }
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("application/json");
		 response.setCharacterEncoding("UTF-8");
		 ObjectMapper mapper = new ObjectMapper();
		 ServiceFile serv = new ServiceFile();
		 StringBuilder sb = new StringBuilder();
		 BufferedReader reader = request.getReader();
		 String line;
		 while((line = reader.readLine()) != null) {
			 sb.append(line);
		 }
		 JSONObject obj = new JSONObject(sb.toString());
		 String msg = obj.getString("msg");
		 boolean out = serv.setdata(msg);
		 if(out) {
			 String json = mapper.writeValueAsString("Operation success.");
			 response.getWriter().write(json);
		 }
		 else {
			 String json = mapper.writeValueAsString("Operation failed.");
			 response.getWriter().write(json);
		 }
	}
}