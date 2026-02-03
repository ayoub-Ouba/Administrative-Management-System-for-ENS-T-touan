package DB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Dao {
	public static Connection connexion() {
			Connection connection = null;	
			 try {     	
		            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ens_peoject", "root", "");
		            System.out.println("valider");
		            
		        } catch (SQLException e) {
		            e.printStackTrace();
		        } 
			 return connection;
		}

}
