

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

import beans.etudiantbean;
import beans.loginbean;

@WebServlet("/chercher_etudiant")
public class chercher_etudiant extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  ObjectMapper mp = new ObjectMapper();
		  ArrayList<etudiantbean> liste = new ArrayList<>();
	       
	        try {
	        	Connection conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
	        	
	        		String cne=request.getParameter("cne");
	        		 PreparedStatement statement = conx.prepareStatement("SELECT * FROM etudiant WHERE CNE = ?");
	                 statement.setString(1, cne); 
	                 
	                  ResultSet res = statement.executeQuery();
	                  etudiantbean et = new etudiantbean();
		            while (res.next()) {
		            	 et.setcne(res.getString(1));
			             et.setnom(res.getString(2));
			             et.setprenom(res.getString(3));
			             et.settelephone(res.getString(4));
			             et.setid_filier(res.getInt(5));
			             et.setid_departement(res.getInt(6));
			             liste.add(et);
		            }
		            String jsondaata = mp.writeValueAsString(liste);
		            if(et.getcne()!=null) {
		            	 response.getWriter().write(jsondaata);
		            }else {
		            	
		            	 response.getWriter().write("ne trouve pas");
		            }
		            
		           
	        } catch (SQLException e) {
	            e.printStackTrace();
	            response.getWriter().write("un problème de connexion. ");
	        } 
	}

}
