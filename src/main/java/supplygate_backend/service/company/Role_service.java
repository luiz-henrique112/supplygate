package supplygate_backend.service.company;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import supplygate_backend.models.dto.role_dto.RoleDTO;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.Role_repository;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.service.Converter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Role_service {
	private Role_repository repo;


	public Role_service(Role_repository repo){
		this.repo = repo;
	}

	public Map<Integer, RoleDTO> getAll(int company_id){
		Map<Integer, RoleDTO> response = new HashMap<>();
		List<Role> roles = repo.findAllByCompany_id(company_id);

		for(Role role : roles){
			RoleDTO dto = Converter.toRoleDTO(role);
			response.put(dto.getId(), dto);
		}
		return response;
	}

	public RoleDTO getRole(int company_id, int id){
		Role role = repo.findByIdAndCompany_id(id, company_id)
				.orElseThrow(() -> new ElementNotFound("Role não encontrada"));
		RoleDTO dto = Converter.toRoleDTO(role);
		return dto;
	}

	public RoleDTO createRole(Role newRole){
		Role createdRole = repo.save(newRole);
		RoleDTO dto = Converter.toRoleDTO(createdRole);
		return dto;
	}

	@ExistsInDB(repository = Role_repository.class, method = "findByIdAndCompany_id")
	public RoleDTO updateRole(Role newRole){
		Role updatedRole = repo.save(newRole);
		RoleDTO dto = Converter.toRoleDTO(updatedRole);
		return dto;
	}

	@Transactional
	@ExistsInDB(repository = Role_repository.class, method = "findByIdAndCompany_id")
	public void deleteRole(Role role){
		int id = role.getId();
		int company_id = role.getCompanyID();
		repo.deleteByIdCompany_id(id, company_id);
	}
}
