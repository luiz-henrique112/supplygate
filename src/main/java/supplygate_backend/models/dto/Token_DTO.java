package supplygate_backend.models.dto;

public class Token_DTO {
	String token;
	String userType;

	public Token_DTO(){
	}

	public String getToken(){
		return this.token;
	}
	public void setToken(String token) {
		this.token = token;
	}

	public String getUserType() {
		return this.userType;
	}
	public void setUserType(String userType){
		this.userType = userType;
	}
}
