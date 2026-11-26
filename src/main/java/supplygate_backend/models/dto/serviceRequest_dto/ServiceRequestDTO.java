package supplygate_backend.models.dto.serviceRequest_dto;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.models.entities.Status;

import java.util.Set;

public class ServiceRequestDTO {
	private int id;
	private String name;
	private String description;
	private String status;
	private Set<ServiceType> types;

	public ServiceRequestDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getId(){return this.id;}
	public void setId(int newId){ this.id = newId;}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String newStatus){
		this.status = newStatus;
	}
	public Set<ServiceType> getServiceTypes() {
		return this.types;
	}

	public void setServiceTypes(Set<ServiceType> serviceTypes) {
		this.types = serviceTypes;
	}
}
