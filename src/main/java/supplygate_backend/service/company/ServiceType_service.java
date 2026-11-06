package supplygate_backend.service.company;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.service.Converter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ServiceType_service {
	private ServiceType_repository repo;
	public ServiceType_service(ServiceType_repository repo) {
		this.repo = repo;
	}

	public Map<Integer, ServiceTypeDTO> getAll(int company_id){
		Map<Integer, ServiceTypeDTO> response = new HashMap<>();
		List<ServiceType> types = repo.findAllByCompany_id(company_id);

		for(ServiceType type : types){
			ServiceTypeDTO dto = Converter.toServiceTypeDTO(type);
			response.put(dto.getId(), dto);
		}

		return response;
	}

	@ExistsInDB(repository = ServiceType_repository.class, method = "findByIdAndCompany_id")
	public ServiceTypeDTO updateServiceType(ServiceType updatedType){
		ServiceType serviceType = repo.save(updatedType);
		ServiceTypeDTO dto = Converter.toServiceTypeDTO(serviceType);
		return dto;
	}
	//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
	// VERIFICAR POSSIBILIDADE DE
	public ServiceTypeDTO createServiceType(ServiceType newType){
		ServiceType serviceType = repo.save(newType);
		ServiceTypeDTO dto = Converter.toServiceTypeDTO(serviceType);
		return dto;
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
