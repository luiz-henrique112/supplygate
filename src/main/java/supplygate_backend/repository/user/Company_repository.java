package supplygate_backend.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplygate_backend.models.entities.Company;

import java.util.Optional;

@Repository
public interface Company_repository extends JpaRepository<Company, Long> {
	Optional<Company> findByEmail(String email);
}
