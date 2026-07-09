package supplygate_backend.models.dto;

public class Login_DTO {

	private String name;
	private String email;
	private String password;
	private String userType;

	public Login_DTO() {}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getUserType(){
		return userType;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
