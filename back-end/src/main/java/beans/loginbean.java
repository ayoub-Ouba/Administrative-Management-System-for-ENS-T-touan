package beans;

public class loginbean {
		private String status;
		private String message;
		private String username;
		private String role;
		private String token;
		
		public String getstatus() {
			return this.status;
		}
		public void setstatus(String status) {
			 this.status=status;
		}
		public String getmessage() {
			return this.message;
		}
		public void setmessage(String message) {
			 this.message=message;
		}
		public String getusername() {
			return this.username;
		}
		public void setusername(String username) {
			 this.username=username;
		}
		
		public String getrole() {
			return this.role;
		}
		public void setrole(String role) {
			 this.role=role;
		}
		public String gettoken() {
			return this.token;
		}
		public void settoken(String token) {
			 this.token=token;
		}
		

	}
