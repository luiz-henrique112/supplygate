package supplygate_backend.security;

import supplygate_backend.models.dto.Login_DTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.Supplier;
import supplygate_backend.repository.user_DB_manipulation.Company_data_manipulation;
import supplygate_backend.repository.user_DB_manipulation.Supplier_data_manipulation;

import java.sql.SQLException;
import java.util.Map;

public class AuthService {

	private final JWT_security jwtService = new JWT_security();

	public Map<String, String> login(Login_DTO login) throws SQLException {

		return switch (login.getUserType()) {

			case "SUPPLIER" -> loginSupplier(login);

			case "COMPANY" -> loginCompany(login);

			default -> throw new IllegalArgumentException("Invalid user type");
		};
	}

	private Map<String, String> loginSupplier(Login_DTO login) throws SQLException {

		Supplier_data_manipulation supplierData = new Supplier_data_manipulation();

		Supplier supplier = new Supplier(
				0,
				0,
				0,
				login.getName(),
				login.getEmail(),
				login.getPassword()
		);

		supplierData.login(supplier);
		Supplier supplierDB = supplierData.get_supplierData();

		return Map.of(
				"token", jwtService.generateToken_supplier(supplierDB),
				"userType", "supplier"
		);
	}

	private Map<String, String> loginCompany(Login_DTO login) throws SQLException {

		Company_data_manipulation companyData = new Company_data_manipulation();

		Company company = new Company(
				0,
				login.getName(),
				login.getEmail(),
				login.getPassword()
		);

		companyData.login(company);
		Company companyDB = companyData.get_companyData();

		return Map.of(
				"token", jwtService.generateToken_company(companyDB),
				"userType", "company"
		);
	}
}
