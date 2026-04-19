package supplygate_backend.service.company;

import supplygate_backend.security.JWT_security;

import supplygate_backend.repository.user_DB_manipulation.Company_data_manipulation;

import java.util.Map;

public class Dashboard_service {
	private final JWT_security jwtService = new JWT_security();

	public Map<String, String> getData(String company_id){
		Company_data_manipulation companyData = new Company_data_manipulation();

		return Map.of("opened_req", company_id,
				"cancelled_req", company_id,
				"reqs_in_progress", company_id,
				"completed_today", company_id);
	}
}
