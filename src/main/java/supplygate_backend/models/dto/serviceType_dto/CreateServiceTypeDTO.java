package supplygate_backend.models.dto.serviceType_dto;

public class CreateServiceTypeDTO {
	private int company_id;
	private int id;
	private String name;
	private String description;

	public CreateServiceTypeDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getCompany_id(){return id;}
	public void setCompany_id(int newId){ this.id = newId;}
}
