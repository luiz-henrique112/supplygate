package supplygate_backend.security;

import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import supplygate_backend.models.dto.Login_DTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.Supplier;
import supplygate_backend.repository.user.Company_repository;
import supplygate_backend.repository.user_DB_manipulation.CompanyOPS_data_manipulation;
/*import supplygate_backend.repository.user_DB_manipulation.Supplier_data_manipulation;*/
import supplygate_backend.rules.exceptions.InvalidCredentials;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Service
public class AuthService {

	private final JWT_security jwtService = new JWT_security();
	private final Company_repository company_rep;

	public AuthService(Company_repository companyRep){
		this.company_rep = companyRep;
	}

	public Map<String, String> login(Login_DTO login) throws SQLException {

		return switch (login.getUserType()) {

			/*case "SUPPLIER" -> loginSupplier(login);*/

			case "COMPANY" -> loginCompany(login);

			default -> throw new IllegalArgumentException("Invalid user type");
		};
	}

	/*private Map<String, String> loginSupplier(Login_DTO login) throws SQLException {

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
		String token = jwtService.generateToken_supplier(supplierDB);

		return Map.of(
				"token", token,
				"userType", "supplier"
		);
	}*/

	private Map<String, String> loginCompany(Login_DTO login) throws SQLException {

		CompanyOPS_data_manipulation companyData = new CompanyOPS_data_manipulation();
		String token = null;

		Company company = new Company(
				0,
				login.getName(),
				login.getEmail(),
				login.getPassword()
		);

		String email = login.getEmail();
		Company companyDB = company_rep.findByEmail(email).isPresent()? company_rep.findByEmail(email).get() : null;

		if (companyDB != null && login.getPassword().equals(companyDB.get_password())){
			token = jwtService.generateToken_company(companyDB);
			//!!!!!!!!!!!        ESCREVER NO OPERADOR TERNÁRIO QUE AO INVÉS DE NULO, LANÇAR LOGO A INVALIDCREDENTIALS
			System.out.println(companyDB.get_password());
			System.out.println(login.getPassword());
		} else {
			throw new InvalidCredentials("Wrong email, password, or an unexpected error occurred");
		}


		return Map.of(
				"token", token,
				"userType", "company"
		);
	}


}
