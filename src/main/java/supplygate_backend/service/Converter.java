package supplygate_backend.service;

import supplygate_backend.models.dto.role_dto.RoleDTO;
import supplygate_backend.models.dto.serviceRequest_dto.ServiceRequestDTO;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.dto.service_dto.Service_register_DTO;
import supplygate_backend.models.dto.supplier_dto.SupplierDTO;
import supplygate_backend.models.entities.*;

public class Converter {
	public Converter(){

	}

	public static ServiceType toServiceType(ServiceTypeDTO dto, int company_id){
		Company company =  new Company(company_id,
				null,
				null,
				null);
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

	public static Role toRole(RoleDTO dto, int company_id){
		Role role = new Role();

		Company roleComp = new Company();
		roleComp.setId(company_id);

		role.setId(dto.getId());
		role.setCompany(roleComp);
		role.setName(dto.getName());
		return role;
	}

	public static RoleDTO toRoleDTO(Role role){
		RoleDTO dto = new RoleDTO();

		dto.setId(role.getId());
		dto.setName(role.getName());
		dto.setServiceTypes(role.getServiceTypes());
		return dto;
	}

	public static Supplier toSupplier(SupplierDTO dto, int company_id){
		Supplier supp = new Supplier();

		Company suppComp = new Company();
		suppComp.setId(company_id);

		supp.setCompany(suppComp);
		supp.setId(dto.getId());
		supp.setName(dto.getName());
		return supp;
	}

	public static SupplierDTO toSupplierDTO(Supplier supp){
		SupplierDTO dto = new SupplierDTO();

		dto.setId(supp.getId());
		dto.setName(supp.getName());
		dto.setRoles(supp.getRoles());
		return dto;
	}

	public static ServiceRequestDTO toServiceRequestDTO(ServiceRequest req){
		ServiceRequestDTO dto = new ServiceRequestDTO();

		dto.setId(req.getId());
		dto.setName(req.getName());
		dto.setDescription(req.getDescription());
		dto.setStatus(req.getStatus().getStatus());

		return dto;
	}

	public ServiceRequest toServiceRequest(ServiceRequestDTO dto, int company_id){
		ServiceRequest req = new ServiceRequest();

		Company reqComp = new Company();
		req.setCompany(reqComp);

		req.setId(dto.getId());
		req.setName(dto.getName());
		req.setDescription(dto.getDescription());
		req.setStatus(Status.valueOf(dto.getStatus().toUpperCase()));
		req.setServiceTypes(dto.getServiceTypes());

		return req;
	}

	// ⚠️ ATENÇÃO (ler antes de mexer neste metodo):
	// A entidade que chega aqui vem do converter e é PARCIAL: só tem o que o DTO trouxe.
	// Dar save(updated) direto SOBRESCREVE com null/0 tudo que o DTO não carrega
	// (roles, senha, company...) e pode apagar os vínculos em supplier_roles sem dar erro.
	// Por isso: carregar a entidade existente (findByIdAndCompanyId) e copiar SÓ os campos
	// do DTO nela. Os roles ficam intocados e são mexidos apenas por atribuirRole/removerRole.
	// Precisa de @Transactional (o Set<Role> é lazy).
}
