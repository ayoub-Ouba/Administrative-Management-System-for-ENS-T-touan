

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
@WebServlet("/api/etudiant")
public class etudiant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conx = null;	
        ObjectMapper mp = new ObjectMapper();
        ArrayList<etudiantbean> liste = new ArrayList<>();
	        try {
	        	conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
	        	if(conx!=null) {
		            PreparedStatement statement = conx.prepareStatement("SELECT * FROM etudiant;");
		            ResultSet res = statement.executeQuery();
		           
		            while (res.next()) {
		            	etudiantbean et = new etudiantbean();
		                et.setcne(res.getString(1));
		                et.setnom(res.getString(2));
		                et.setprenom(res.getString(3));
		                et.settelephone(res.getString(4) );
		                et.setid_filier(res.getInt(5));
		                et.setid_departement(res.getInt(6));
		                liste.add(et);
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
	          
	            response.getWriter().write(e.getMessage());
	        }   
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 try {
		      	Connection conx = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
	      		String CNE=request.getParameter("CNE");
	      		String Nom=request.getParameter("Nom");
	      		String prenom=request.getParameter("prenom");
	      		String telephone=request.getParameter("telephone");
	      		String id_filier=request.getParameter("id_filier");
	      		String id_departement=request.getParameter("id_departement");
	      		
	      		 PreparedStatement statement2 = conx.prepareStatement("SELECT * FROM etudiant  WHERE CNE = ?;");
	      		 statement2.setString(1, CNE); 
		         ResultSet res2 = statement2.executeQuery();
		         String cne_trouver=null;
		          
		          while (res2.next()) {
		        	 cne_trouver = res2.getString(1);
		          }
		          if(cne_trouver==null) {
		        	  etudiantbean et = new etudiantbean();
		        	  if(et.validation_tele(telephone)==true && et.validation_cne(CNE)==true ) {
		        		  PreparedStatement statement = conx.prepareStatement("INSERT INTO etudiant(CNE, Nom, prenom, telephone, id_filier, id_departement) VALUES (?,?,?,?,?,?)");
					      	statement.setString(1,CNE ); 
				            statement.setString(2, Nom ); 
				            statement.setString(3,prenom ); 
				            statement.setString(4, telephone ); 
				            statement.setString(5,id_filier ); 
				            statement.setString(6, id_departement ); 
				            statement.executeUpdate();
				            response.getWriter().write("valider");
				            
			      		}else if(et.validation_cne(CNE)==false) {
			      			response.getWriter().write("invalid cne");
			      		}else if(et.validation_tele(telephone)==false) {
			      			response.getWriter().write("invalid telephone");
			      		}
		          }else if(cne_trouver!=null) {response.getWriter().write("CNE déja trouver");}
		            
		     } catch (SQLException e) {
		          e.printStackTrace();
		          response.getWriter().write(e.getMessage());
		     } 
	}
}