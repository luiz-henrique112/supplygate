package supplygate_backend.service.company;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.Role_repository;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Role_service {
	private Role_repository repo;


	public Role_service(Role_repository repo){
		this.repo = repo;
	}

	public Map<Integer, Role> getAll(int company_id){
		Map<Integer, Role> response = new HashMap<>();
		List<Role> roles = repo.findAllByCompany_id(company_id);

		for(Role role : roles){
			response.put(role.getId(), role);
		}

		return response;
	}

	public Role getRole(int company_id, int id){
		return repo.findByIdAndCompany_id(id, company_id)
				.orElseThrow(() -> new ElementNotFound("Role não encontrada"));

	}

	public Role createRole(Role newRole){
		Role createdRole = repo.save(newRole);
		return createdRole;
	}

	@ExistsInDB(repository = Role_repository.class, method = "findByIdAndCompany_id")
	public Role updateRole(Role newRole){
		Role updatedRole = repo.save(newRole);
		return updatedRole;
	}

	@Transactional
	@ExistsInDB(repository = Role_repository.class, method = "findByIdAndCompany_id")
	public void deleteRole(Role role){
		int id = role.getId();
		int company_id = role.getCompanyID();
		repo.deleteByIdCompany_id(id, company_id);
	}
}
