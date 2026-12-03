package supplygate_backend.service.company;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import supplygate_backend.models.dto.role_dto.RoleDTO;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.Role_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.service.Converter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class Role_service {
	private Role_repository repo;


	public Role_service(Role_repository repo){
		this.repo = repo;
	}

	public Map<Integer, RoleDTO> getAll(int company_id){
		Map<Integer, RoleDTO> response = new HashMap<>();
		List<Role> roles = repo.findAllByCompany_Id(company_id);

		for(Role role : roles){
			RoleDTO dto = Converter.toRoleDTO(role);
			response.put(dto.getId(), dto);
		}
		return response;
	}

	public RoleDTO getRole(int company_id, int id){
		Role role = repo.findByIdAndCompany_Id(id, company_id)
				.orElseThrow(() -> new ElementNotFound("Role não encontrada"));
		RoleDTO dto = Converter.toRoleDTO(role);
		return dto;
	}

	public RoleDTO createRole(Role newRole, int company_id){
		// newRole = getRoleData(dto, company_id);
		Role createdRole = repo.save(newRole);
		RoleDTO newdto = Converter.toRoleDTO(createdRole);
		return newdto;
	}

	@ExistsInDB(repository = Role_repository.class,
				method = "findByIdAndCompany_Id")
	public RoleDTO updateRole(Role role, int company_id){
		Role newRole = getRoleData(role, company_id);
		Role updatedRole = repo.save(newRole);
		RoleDTO newdto = Converter.toRoleDTO(updatedRole);
		return newdto;
	}

	@Transactional
	@ExistsInDB(repository = Role_repository.class,
				method = "findByIdAndCompany_Id")
	public void deleteRole(Role role){
		int id = role.getId();
		int company_id = role.getCompanyID();
		repo.deleteByIdAndCompany_Id(id, company_id);
	}

	 private Role getRoleData(Role role, int company_id){
		Role DBrole = repo.findByIdAndCompany_Id(role.getId(), company_id)
				.orElseThrow(() -> new ElementNotFound("Role não encontrada"));

		String name = role.getName();
		int id = role.getId();
		Set<ServiceType> types = role.getServiceTypes();

		DBrole.setName(name);
		DBrole.setId(id);
		if(types != null){
			DBrole.setServiceTypes(types);
		}

		return DBrole;
	}

	// DEPOIS AJUSTAR CONVERTER E RECEBIMENTOS DE COMPANY_ID PELA COMPANY DA ENTIDADE, E NÃO PELO METODO DIRETO
}
