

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




@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		 String email = request.getParameter("email");
//
//	        // Print out the received email value
//	        System.out.println("Email received: " + email);
//
//	        // You can also send a response back to the client if needed
//	        response.setContentType("text/plain");
//	        response.setCharacterEncoding("UTF-8");
//	        response.getWriter().write("Email received: " + email);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        ObjectMapper mp = new ObjectMapper();
       
        try {
        	Connection conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
        	
        		String username=request.getParameter("username");
        		String password=request.getParameter("password");
        		
        		  PreparedStatement statement = conx.prepareStatement("SELECT * FROM user WHERE username = ? AND password = ?");
                  statement.setString(1, username); 
                  statement.setString(2, password); 
                  ResultSet res = statement.executeQuery();
                  loginbean f = new loginbean();
	            while (res.next()) {
	            	
	                f.setstatus("200");
	                f.setmessage("valider");
	                f.setusername(res.getString(2));
	                f.setrole(res.getString(4));
	               
	            }
	            String jsondaata = mp.writeValueAsString(f);
//	            response.setContentType("application/json");
//	            response.setContentType("application/json");
//	            response.addHeader("Access-Control-Allow-Origin", "*");
//	            response.addHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
//	            response.addHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
	           
	            if(f.getstatus()!=null) {
	            	
	            	 response.getWriter().write(jsondaata);
	            }else {
	            	loginbean f2 = new loginbean();
	            	 f2.setstatus("500");
	            	 f2.setmessage("Username ou Mot de passe incorrect");
	            	 response.getWriter().write( mp.writeValueAsString(f2));
	            }
	            
	           
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("un problème de connexion. ");
        }  
	}
	


}

