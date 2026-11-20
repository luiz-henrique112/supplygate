package supplygate_backend.repository.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplygate_backend.models.entities.ServiceType;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceType_repository extends JpaRepository<ServiceType, Long> {


		List<ServiceType> findAllByCompany_Id(int company_id);

		Optional<ServiceType> findById(int id);

		Optional<ServiceType> findByIdAndCompany_Id(int id, int company_id);

		void deleteByIdAndCompany_Id(int id, int company_id);

		boolean existsByIdAndCompany_id(int id, int company_id);

}
