package supplygate_backend.repository.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplygate_backend.models.entities.Role;

import java.util.List;
import java.util.Optional;

@Repository
public interface Role_repository extends JpaRepository<Role, Long> {

	Optional<Role> findByIdAndCompany_Id(int id, int company_id);

	List<Role> findAllByCompany_Id(int company_id);

	void deleteByIdAndCompany_Id(int id, int company_id);
}

