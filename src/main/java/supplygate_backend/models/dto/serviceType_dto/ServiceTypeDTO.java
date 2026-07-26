package supplygate_backend.models.dto.serviceType_dto;


public class ServiceTypeDTO {
	private int company_id;
	private int id;
	private String name;
	private String description;

	public ServiceTypeDTO() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public int getId(){return this.id;}
	public void setId(int newId){ this.id = newId;}

	public int getCompany_id(){return id;}
	public void setCompany_id(int newId){ this.id = newId;}
}