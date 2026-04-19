package supplygate_backend.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import supplygate_backend.security.JWT_security;
import supplygate_backend.service.company.Dashboard_service;


import java.sql.SQLException;

@RestController
@RequestMapping("/api/company")
public class Company_Controller {
	JWT_security jwtService = new JWT_security();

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

	@PostMapping("/service-types")
	public ResponseEntity<?> serviceTypes() throws SQLException {
		return null;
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
