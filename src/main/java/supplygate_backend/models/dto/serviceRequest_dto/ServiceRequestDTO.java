package supplygate_backend.models.dto.serviceRequest_dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

public class ServiceRequestDTO {
	private int id;

	@NotBlank
	@Size(max = 100)
	private String name;

	@Size(max = 1000)
	private String description;

	// Só sai na resposta: o status nunca é aceito do cliente.
	// Quem decide o status é a Service (ex.: OPEN na criação).
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private String status;

	// No JSON: "serviceTypeIds": [1, 4, 7]
	// Se o update não for alterar os types, tire o @NotEmpty.
	@NotEmpty
	private Set<Integer> serviceTypeIds = new HashSet<>();

	public ServiceRequestDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getId() { return this.id; }
	public void setId(int newId) { this.id = newId; }

	public String getStatus() { return this.status; }
	public void setStatus(String newStatus) { this.status = newStatus; }

	public Set<Integer> getServiceTypeIds() { return this.serviceTypeIds; }
	public void setServiceTypeIds(Set<Integer> serviceTypeIds) { this.serviceTypeIds = serviceTypeIds; }
}