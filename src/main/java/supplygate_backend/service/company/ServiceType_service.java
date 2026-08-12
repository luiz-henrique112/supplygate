package supplygate_backend.service.company;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import supplygate_backend.models.entities.ServiceType;
//import supplygate_backend.repository.service_DB_manipulation.ServiceType_data_manipulation;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.repository.user_DB_manipulation.CompanyOPS_data_manipulation;
import supplygate_backend.rules.annotations.ExistsInDB;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ServiceType_service {
	private ServiceType_repository repo;
	public ServiceType_service(ServiceType_repository repo) {
		this.repo = repo;
	}

	public Map<Integer, ServiceType> getAll(HttpServletRequest request){
		Map<Integer, ServiceType> response = new HashMap<>();
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		List<ServiceType> types = repo.findAllByCompany_id(company_id);

		for(ServiceType type : types){
			response.put(type.getId(), type);
		}

		return response;
	}

	@ExistsInDB(repository = ServiceType_repository.class, method = "findByIdAndCompany_id")
	public ServiceType updateServiceType(ServiceType updatedType){
		ServiceType serviceType = repo.save(updatedType);
		return serviceType;
	}
	//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
	// VERIFICAR POSSIBILIDADE DE
	public ServiceType createServiceType(ServiceType newType){
		ServiceType serviceType = repo.save(newType);
		return serviceType;
	}

	@Transactional
	@ExistsInDB(repository = ServiceType_repository.class, method = "findByIdAndCompany_id")
	public void deleteServiceType(ServiceType serviceType){
		int id = serviceType.getId();
		repo.deleteById(id);
	}

//	public Map<String, Map<Integer, ServiceType>> getServiceTypes(int company_id) throws SQLException {
//		ServiceType_data_manipulation company_data_manipulation = new ServiceType_data_manipulation();
//		Map<Integer, ServiceType> serviceTypes = company_data_manipulation.getServiceTypes(company_id);
//
//		return Map.of("service_types", serviceTypes);
//	}


}
