package supplygate_backend.service.company;

import org.springframework.transaction.annotation.*;
import org.springframework.stereotype.Service;
import supplygate_backend.models.dto.serviceRequest_dto.ServiceRequestDTO;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.entities.ServiceRequest;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.models.entities.Status;
import supplygate_backend.repository.service.ServiceRequest_repository;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.rules.exceptions.InvalidOperation;
import supplygate_backend.service.Converter;

import java.util.*;

@Service
public class ServiceRequest_service {
	private ServiceRequest_repository repo;
	private ServiceType_service typeService;

	public ServiceRequest_service(ServiceRequest_repository repo, ServiceType_service typeService) {
		this.repo = repo;
		this.typeService = typeService;
	}

	public Map<Integer, ServiceRequestDTO> getAll(int company_id){
		Map<Integer, ServiceRequestDTO> response = new HashMap<>();
		List<ServiceRequest> reqs = repo.findAllByCompany_Id(company_id);

		for(ServiceRequest req : reqs){
			ServiceRequestDTO dto = Converter.toServiceRequestDTO(req);
			response.put(dto.getId(), dto);
		}

		return response;
	}

	public ServiceRequestDTO getRequest(int id, int company_id){
		ServiceRequest req = repo.findByIdAndCompany_Id(id, company_id)
				.orElseThrow(() -> new ElementNotFound("Requisição não encontrada"));

		ServiceRequestDTO dto = Converter.toServiceRequestDTO(req);
		return dto;
	}

	public ServiceRequestDTO createRequest(ServiceRequest newReq, Set<Integer> INTtypes, int company_id){
		Set<ServiceType> types = getTypes(INTtypes, company_id);
		newReq.setServiceTypes(types);
		newReq.setStatus(Status.OPEN);
		ServiceRequest req = repo.save(newReq);
		ServiceRequestDTO dto = Converter.toServiceRequestDTO(req);
		return dto;
	}

	@Transactional
	@ExistsInDB(repository = ServiceRequest_repository.class,
			method = "findByIdAndCompany_Id")
	public ServiceRequestDTO updateServiceRequest(ServiceRequest req, int company_id){
		ServiceRequest updatedReq = getReqData(req, company_id);
		ServiceRequest request = repo.save(updatedReq);
		ServiceRequestDTO dto = Converter.toServiceRequestDTO(request);
		return dto;
	}

	@Transactional
	@ExistsInDB(repository = ServiceRequest_repository.class,
			method = "findByIdAndCompany_Id")
	public void deleteServiceRequest(ServiceRequest req){
		int id = req.getId();
		int company_id = req.getCompanyId();
		repo.deleteByIdAndCompany_Id(id, company_id);
	}

	private ServiceRequest getReqData(ServiceRequest req, int company_id){
		ServiceRequest DBreq = repo.findByIdAndCompany_Id(req.getId(), company_id)
				.orElseThrow(() -> new ElementNotFound("Requisição não encontrada"));

		String name = req.getName();
		String description = req.getDescription();
		Status status = req.getStatus();

		if(updateValidation(name,
							description,
							status,
							DBreq)){
			DBreq.setName(name);
			DBreq.setDescription(description);
			DBreq.setStatus(status);
		} else {
			throw new InvalidOperation("Operação inválida");
		}

		return DBreq;
	}

	private Set<ServiceType> getTypes(Set<Integer> INTtypes, int company_id){
		ServiceType_repository typeRepo = typeService.getTypeRepo();
		Set<ServiceType> types = new HashSet<>();

		for (int type : INTtypes){
			ServiceType DBtype = typeRepo.findByIdAndCompany_Id(type, company_id).orElseThrow(() -> new ElementNotFound("Service type não encontrado"));
			types.add(DBtype);
		}

		return types;
	}

	private boolean updateValidation(String newName,
							 String newDescription,
							 Status newStatus,
							 ServiceRequest DBreq){
		Status status = DBreq.getStatus();

		return switch(status){
			case OPEN -> true;

			case CANCELLED, COMPLETED -> false;

			case IN_PROGRESS -> DBreq.getName().equals(newName) &&
								DBreq.getDescription().equals(newDescription) &&
								(newStatus.equals(Status.CANCELLED) || newStatus.equals(Status.COMPLETED));
		};
	}
}