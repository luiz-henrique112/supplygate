package supplygate_backend.models.dto.role_dto;

import supplygate_backend.models.entities.ServiceType;

import java.util.Set;

public class RoleDTO {
	private int id;
	private int serviceTypeId;
	private String name;
	private Set<ServiceType> types;

	public RoleDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public int getServiceTypeId() { return serviceTypeId; }
	public void setServiceTypeId(int serviceTypeId) { this.serviceTypeId = serviceTypeId; }

	public int getId(){return this.id;}
	public void setId(int newId){ this.id = newId;}
}
