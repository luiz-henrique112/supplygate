package supplygate_backend.repository.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplygate_backend.models.entities.ServiceRequest;
import supplygate_backend.models.entities.ServiceType;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRequest_repository extends JpaRepository<ServiceType, Long> {

	List<ServiceRequest> findAllByCompany_Id(int company_id);

	Optional<ServiceRequest> findById(int id);

	Optional<ServiceRequest> findByIdAndCompany_Id(int id, int company_id);

	void deleteByIdCompany_Id(int id, int company_id);
}
