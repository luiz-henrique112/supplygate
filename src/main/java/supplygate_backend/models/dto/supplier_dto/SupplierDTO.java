package supplygate_backend.models.dto.supplier_dto;

import supplygate_backend.models.entities.Role;

import java.util.Set;

public class SupplierDTO {
	private int id;
	private Set<Role> roles;
	private String name;

	public SupplierDTO(){}

	public int getId(){
		return this.id;
	}
	public void setId(int id){
		this.id = id;
	}

	public String getName(){
		return this.name;
	}
	public void setName(String name){
		this.name = name;
	}

	public Set<Role> getRoles(){return this.roles;}
	public void setRoles(Set<Role> roles){
		this.roles = roles;
	}
}
