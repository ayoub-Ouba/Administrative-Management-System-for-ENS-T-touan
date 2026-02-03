package beans;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class etudiantbean {
	private String cne;
	private String nom;
	private String prenom;
	
	private String telephone;
	private int id_filier;
	private int id_departement;
	
	public String getcne() {
		return this.cne;
	}
	public void setcne(String cne) {
		 this.cne=cne;
	}
	public boolean validation_cne(String cne) {
		 String regex = "^[A-Z]{1}[0-9]{9}$";
		 Pattern pattern = Pattern.compile(regex);
		 Matcher matcher = pattern.matcher(cne);
		 return matcher.matches();
	}
	public String getnom() {
		return this.nom;
	}
	public void setnom(String nom) {
		 this.nom=nom;
	}
	public String getprenom() {
		return this.prenom;
	}
	public void setprenom(String prenom) {
		 this.prenom=prenom;
	}
	
	public String gettelephone() {
		return this.telephone;
	}

	public void settelephone(String telephone) {
		
		 this.telephone=telephone;
	}
	public int getid_filier() {
		return this.id_filier;
	}
	public void setid_filier(int id_filier) {
		 this.id_filier=id_filier;
	}
	public int getid_departement() {
		return this.id_departement;
	}
	public void setid_departement(int id_departement) {
		 this.id_departement=id_departement;
	}
	public boolean validation_tele(String telephone) {
		 String regex = "^[0-9]+$";
		 Pattern pattern = Pattern.compile(regex);
		 Matcher matcher = pattern.matcher(telephone);
		 return matcher.matches();
	}
	


}
