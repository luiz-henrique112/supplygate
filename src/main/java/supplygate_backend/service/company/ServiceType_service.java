package supplygate_backend.service.company;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceRequest;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.service.Converter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class ServiceType_service {
	private ServiceType_repository repo;
	public ServiceType_service(ServiceType_repository repo) {
		this.repo = repo;
	}

	public Map<Integer, ServiceTypeDTO> getAll(int company_id){
		Map<Integer, ServiceTypeDTO> response = new HashMap<>();
		List<ServiceType> types = repo.findAllByCompany_Id(company_id);

		for(ServiceType type : types){
			ServiceTypeDTO dto = Converter.toServiceTypeDTO(type);
			response.put(dto.getId(), dto);
		}

		return response;
	}

	@ExistsInDB(repository = ServiceType_repository.class,
				method = "findByIdAndCompany_Id")
	public ServiceTypeDTO updateServiceType(ServiceType updatedServiceType, int company_id){
		ServiceType updatedType = getTypeData(updatedServiceType, company_id);
		ServiceType serviceType = repo.save(updatedType);
		ServiceTypeDTO dto = Converter.toServiceTypeDTO(serviceType);
		return dto;
	}

	public ServiceTypeDTO createServiceType(ServiceType newType){
		ServiceType serviceType = repo.save(newType);
		ServiceTypeDTO dto = Converter.toServiceTypeDTO(serviceType);
		return dto;
	}

	@Transactional
	@ExistsInDB(repository = ServiceType_repository.class,
				method = "findByIdAndCompany_Id")
	public void deleteServiceType(ServiceType serviceType){
		int id = serviceType.getId();
		int company_id = serviceType.getCompanyId();
		repo.deleteByIdAndCompany_Id(id, company_id);
	}

	public ServiceType_repository getTypeRepo(){
		return this.repo;
	}

	private ServiceType getTypeData(ServiceType type, int company_id){
		ServiceType DBtype = repo.findByIdAndCompany_Id(type.getId(), company_id)
				.orElseThrow(() -> new ElementNotFound("Service Type não encontrado"));

		String name = type.getName();
		int id = type.getId();
		Set<Role> roles = type.getRoles();
		Set<ServiceRequest> reqs = type.getReqs();

		DBtype.setName(name);
		DBtype.setId(id);
		if(roles != null){
			DBtype.setRoles(roles);
		}
		if(reqs != null){
			DBtype.setReqs(reqs);
		}

		return DBtype;
	}

}
