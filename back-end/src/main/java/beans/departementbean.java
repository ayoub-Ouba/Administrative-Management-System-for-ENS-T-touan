package beans;

public class departementbean {
		private int id;
		private String titre;
		private String chef_departement;
		
		public int getid() {
			return this.id;
		}
		public void setid(int id) {
			 this.id=id;
		}
		public String gettitre() {
			return this.titre;
		}
		public void settitre(String titre) {
			 this.titre=titre;
		}
		
		public String getchef_departement() {
			return this.chef_departement;
		}
		public void setchef_departement(String chef_departement) {
			 this.chef_departement=chef_departement;
		}

	}
