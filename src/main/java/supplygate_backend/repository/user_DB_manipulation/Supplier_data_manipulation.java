/*
package supplygate_backend.repository.user_DB_manipulation;

import supplygate_backend.rules.exceptions.InvalidCredentials;
import supplygate_backend.models.entities.*;
import supplygate_backend.repository.ConnectionDB;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Supplier_data_manipulation {
		public Supplier supplier_data = new Supplier(*/
/**//*

				0,
				0,
				0,
				null,
				null,
				null
		);

	private void executeDBCommand(String action,
									 String command,
									 Supplier supplier)
			throws SQLException {

		try(PreparedStatement stmt = ConnectionDB.connect().prepareStatement(command)){
			switch(action){
				case "login" -> {
					stmt.setString(1, supplier.get_name());
					stmt.setString(2, supplier.get_email());
					stmt.setString(3, supplier.get_password());
					ResultSet rs = stmt.executeQuery();

					if(rs.next()){
						int id = rs.getInt("id");
						int company_id = rs.getInt("company_id");
						int role_id = rs.getInt("role_id");
						String name = rs.getString("name");
						String email = rs.getString("email");
						String password = rs.getString("password");

						supplier_data.setId(id);
						supplier_data.setCompany_id(company_id);
						supplier_data.set_roleID(role_id);
						supplier_data.set_name(name);
						supplier_data.set_email(email);
						supplier_data.set_password(password);
					} else {
						throw new InvalidCredentials("Credentials not found, try again.");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void login(Supplier supplier) throws SQLException {
		String command = "SELECT * FROM suppliers WHERE name = ? AND email = ? AND password = ?;";
		String action = "login";
		executeDBCommand(action, command, supplier);
	}

	public Supplier get_supplierData(){
		return supplier_data;
	}
}
*/
