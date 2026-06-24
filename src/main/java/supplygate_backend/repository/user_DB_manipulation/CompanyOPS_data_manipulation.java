package supplygate_backend.repository.user_DB_manipulation;

import supplygate_backend.rules.exceptions.InvalidCredentials;
import supplygate_backend.models.entities.*;
import supplygate_backend.repository.ConnectionDB;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompanyOPS_data_manipulation {
	public Company company_data = new Company(0, null, null, null);
	private int company_id = 0;

	private <T> void executeDBCommand(Action action,
										 Company company) throws SQLException {
		// quando for na req de pegar os dados, o metodo que chamar o executedbcommand vai ter que ter uma lógica pra retornar as coisas certinho

		try (PreparedStatement stmt = ConnectionDB.connect().prepareStatement(action.getQuery())) {
			switch (action) {
				case LOGIN -> {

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
		executeDBCommand(Action.LOGIN, company);
	}

	public Company get_companyData(){
		return company_data;
	}
}

enum Action {
	LOGIN("SELECT * FROM companies WHERE name = ? AND email = ? AND password = ?");

	private final String query;

	Action(String query) {
		this.query = query;
	}

	public String getQuery() {
		return query;
	}
}
