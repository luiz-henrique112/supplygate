package supplygate_backend.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import supplygate_backend.models.dto.serviceType_dto.CreateServiceTypeDTO;
import supplygate_backend.models.dto.serviceType_dto.UpdateServiceTypeDTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.security.JWT_security;
import supplygate_backend.service.company.Dashboard_service;
import supplygate_backend.service.company.ServiceType_service;


import java.sql.SQLException;
import java.util.Arrays;

@RestController
@RequestMapping("/api/company")
public class Company_Controller {
	JWT_security jwtService = new JWT_security();
	private final ServiceType_service serviceType_S;

	public Company_Controller(ServiceType_service serviceType_S){
		this.serviceType_S = serviceType_S;
	}

	@GetMapping("/dashboard")
	public ResponseEntity<?> dashboard(HttpServletRequest request) throws SQLException {
		Dashboard_service dashboard_S = new Dashboard_service();
		String companyID = request.getAttribute("company_id").toString();

		return ResponseEntity.ok(dashboard_S.getData(companyID));
	}

	@PostMapping("/settings")
	public ResponseEntity<?> settings() throws SQLException {
		return null;
	}

	@PostMapping("/suppliers")
	public ResponseEntity<?> suppliers() throws SQLException {
		return null;
	}

	@PostMapping("/roles")
	public ResponseEntity<?> roles() throws SQLException {
		return null;
	}

	@GetMapping("/service-types/get-service-types")
	public ResponseEntity<?> serviceTypes_G(HttpServletRequest request) throws SQLException {

		return ResponseEntity.ok(serviceType_S.getAll(request));
	}

	@PatchMapping("/service-types/update-service-type/{id}")
	public ResponseEntity<?> serviceTypes_P(HttpServletRequest request, @PathVariable(name="id") int id, @RequestBody UpdateServiceTypeDTO dto) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		Company company =  new Company(company_id, null, null, null);
		ServiceType updatedType = new ServiceType(0,
				company,
				dto.getName(),
				dto.getDescription());

		return ResponseEntity.ok(serviceType_S.updateServiceType(updatedType));
	}

	@PostMapping("/service-types/create-service-type")
	public ResponseEntity<?> create_serviceType(CreateServiceTypeDTO dto, HttpServletRequest request){
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		Company company =  new Company(company_id, null, null, null);
		ServiceType newType = new ServiceType(0,
												company,
												dto.getName(),
												dto.getDescription());

		return ResponseEntity.ok(serviceType_S.createServiceType(newType));
	}
	//CONSERTAR NOME DESSA URL NO REACT/FRONT
	@PostMapping("/service-requests")
	public ResponseEntity<?> serviceRequests() throws SQLException {
		return null;
	}

	@PostMapping("/new-supplier")
	public ResponseEntity<?> newSuplier() throws SQLException {
		return null;
	}

	@PostMapping("/new-role")
	public ResponseEntity<?> newRole() throws SQLException {
		return null;
	}

	@PostMapping("/new-service-type")
	public ResponseEntity<?> newServiceType() throws SQLException {
		return null;
	}

	@PostMapping("/new-service-request")
	public ResponseEntity<?> newServiceRequest() throws SQLException {
		return null;
	}

}
