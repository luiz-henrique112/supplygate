package supplygate_backend.models.dto.serviceRequest_dto;
import supplygate_backend.models.entities.Status;

public class ServiceRequestDTO {
	private int id;
	private String name;
	private String description;
	private Status status;

	public ServiceRequestDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getId(){return this.id;}
	public void setId(int newId){ this.id = newId;}

	public String getStatus() {
		return status.getStatus();
	}
	public void setStatus(Status newStatus){
		this.status = newStatus;
	}
}
