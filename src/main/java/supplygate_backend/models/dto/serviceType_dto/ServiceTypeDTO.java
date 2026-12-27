package supplygate_backend.models.dto.serviceType_dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ServiceTypeDTO {
	private int id;

	@NotBlank
	@Size(max = 50)
	private String name;

	@Size(max = 300)
	private String description;

	public ServiceTypeDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getId() { return this.id; }
	public void setId(int newId) { this.id = newId; }
}