

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;

import beans.departementbean;
import beans.loginbean;

@WebServlet("/dashbord")
public class dashbord extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 ObjectMapper mp = new ObjectMapper();
		 ArrayList<String> liste = new ArrayList<>();
	       
	        try {
	        	Connection conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
	        		  PreparedStatement statement = conx.prepareStatement("SELECT count(*) FROM etudiant ");
	                  ResultSet res = statement.executeQuery();
	                  PreparedStatement statement2 = conx.prepareStatement("SELECT count(*) FROM departement ");
	                  ResultSet res2 = statement2.executeQuery();
	                  PreparedStatement statement3 = conx.prepareStatement("SELECT count(*) FROM filiere");
	                  ResultSet res3= statement3.executeQuery();
	                  String dd="";
			while(res.next()) {    
				dd=res.getString(1);
			}
			
			while(res2.next()) {    
				dd=dd+";"+res2.getString(1);
			}
			
			while(res3.next()) {    
				dd=dd+";"+res3.getString(1);
				
			}
			
			
		            
			
            response.getWriter().write(dd);  
		           
	        } catch (SQLException e) {
	            e.printStackTrace();
	            response.getWriter().write("error");
	        }  
	}

	

}
