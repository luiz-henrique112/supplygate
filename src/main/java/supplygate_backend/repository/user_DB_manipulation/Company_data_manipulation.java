package supplygate_backend.repository.user_DB_manipulation;

import supplygate_backend.rules.exceptions.InvalidCredentials;
import supplygate_backend.models.entities.*;
import supplygate_backend.repository.ConnectionDB;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Company_data_manipulation {
	public Company company_data = new Company(0, null, null, null);

	private void executeDBCommand(String action,
									 String command,
									 Company company,
									 Role role,
									 ServiceType service_type,
									 ServiceRequest service_request,
									 Supplier supplier) throws SQLException {

		try(PreparedStatement stmt = ConnectionDB.connect().prepareStatement(command)){
			switch(action){
				case "login" -> {
					stmt.setString(1, company.get_name());
					stmt.setString(2, company.get_email());
					stmt.setString(3, company.get_password());
					ResultSet rs = stmt.executeQuery();

					if (rs.next()) {
						int id = rs.getInt("id");
						String name = rs.getString("name");
						String email = rs.getString("email");
						String password = rs.getString("password");

						company_data.setID(id);
						company_data.set_name(name);
						company_data.set_email(email);
						company_data.set_password(password);
					} else {
						throw new InvalidCredentials("Credentials not found, try again.");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void login(Company company) throws SQLException {
		String command = "SELECT * FROM companies WHERE name = ? AND email = ? AND password = ?;";
		String action = "login";
		executeDBCommand(action, command, company, null, null, null, null);
	}

	public Company get_companyData(){
		return company_data;
	}
}
