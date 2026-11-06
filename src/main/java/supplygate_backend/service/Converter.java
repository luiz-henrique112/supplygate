package supplygate_backend.service;

import supplygate_backend.models.dto.role_dto.RoleDTO;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.dto.supplier_dto.SupplierDTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.models.entities.Supplier;

public class Converter {
	public Converter(){

	}

	public static ServiceType toServiceType(ServiceTypeDTO dto, int company_id){
		Company company =  new Company(company_id, null, null, null);
		ServiceType convertedType = new ServiceType();

		convertedType.setName(dto.getName());
		convertedType.setDescription(dto.getDescription());
		convertedType.setCompany(company);
		convertedType.setId(dto.getId());

		return convertedType;
	}

	public static ServiceTypeDTO toServiceTypeDTO(ServiceType type){
		ServiceTypeDTO dto = new ServiceTypeDTO();

		dto.setId(type.getId());
		dto.setName(type.getName());
		dto.setDescription(type.getDescription());
		return dto;
	}

	public static RoleDTO toRoleDTO(Role role){
		RoleDTO dto = new RoleDTO();

		dto.setId(role.getId());
		dto.setName(role.getName());
		dto.setServiceTypes(role.getServiceTypes());
		return dto;
	}

	public static SupplierDTO toSupplierDTO(Supplier supp){
		SupplierDTO dto = new SupplierDTO();

		dto.setId(supp.getId());
		dto.setName(supp.getName());
		dto.setRoles(supp.getRoles());
		return dto;
	}
}
