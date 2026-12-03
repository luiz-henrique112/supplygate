package supplygate_backend.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplygate_backend.models.entities.Supplier;

import java.util.List;
import java.util.Optional;

@Repository
public interface Supplier_repository extends JpaRepository<Supplier, Long> {

	Optional<Supplier> findByIdAndCompany_Id(int id, int company_id);

	List<Supplier> findAllByCompany_Id(int company_id);

	void deleteByIdAndCompany_Id(int id, int company_id);
}
