package servlet;
import beans.departementbean;
import beans.loginbean;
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



@WebServlet("/api/departements")
public class Departement extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conx = null;	
        ObjectMapper mp = new ObjectMapper();
        ArrayList<departementbean> liste = new ArrayList<>();
	        try {
	        	conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
	        	if(conx!=null) {
		            PreparedStatement statement = conx.prepareStatement("SELECT * FROM departement;");
		            ResultSet res = statement.executeQuery();
		           
		            while (res.next()) {
		            	departementbean f = new departementbean();
		                f.settitre(res.getString(2));
		                f.setchef_departement(res.getString(3));
		                f.setid(res.getInt(1));
		                liste.add(f);
		            }
		            
		            String jsondaata = mp.writeValueAsString(liste);
		            response.setContentType("application/json");
		            response.getWriter().write(jsondaata);
	        	 }else {
	              	 response.setContentType("application/json");
	    	         response.getWriter().write("un probleme de connection ");
	    	        }
	
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }   
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	       
        try {
        	Connection conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
        	
        		String chef_departement=request.getParameter("chef_departement");
        		String intitulé=request.getParameter("intitulé");
        		
        		  PreparedStatement statement = conx.prepareStatement("INSERT INTO departement (titre, chef_departement)VALUES (?,?)");
                  statement.setString(1,intitulé ); 
                  statement.setString(2, chef_departement ); 
                  statement.executeUpdate();
                 
                  response.getWriter().write("valider");
                  
	           
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("un problème de connexion. ");
        }  
	}

}
