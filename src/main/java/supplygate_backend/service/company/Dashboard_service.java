package supplygate_backend.service.company;

import supplygate_backend.repository.user_DB_manipulation.CompanyOPS_data_manipulation;

import java.util.Map;

public class Dashboard_service {

	public Map<String, String> getData(String company_id){
		CompanyOPS_data_manipulation companyData = new CompanyOPS_data_manipulation();

		return Map.of("opened_req", company_id,
				"cancelled_req", company_id,
				"reqs_in_progress", company_id,
				"completed_today", company_id);
	}
}
