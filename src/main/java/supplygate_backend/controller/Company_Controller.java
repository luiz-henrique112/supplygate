package supplygate_backend.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import supplygate_backend.models.dto.role_dto.RoleDTO;
import supplygate_backend.models.dto.serviceRequest_dto.ServiceRequestDTO;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.dto.supplier_dto.SupplierDTO;
import supplygate_backend.models.entities.*;
import supplygate_backend.security.JWT_security;
import supplygate_backend.service.Converter;
import supplygate_backend.service.company.Dashboard_service;
import supplygate_backend.service.company.Role_service;
import supplygate_backend.service.company.ServiceRequest_service;
import supplygate_backend.service.company.ServiceType_service;
import supplygate_backend.service.supplier.Supplier_service;


import java.sql.SQLException;
import java.util.Set;

@RestController
@RequestMapping("/api/company")
public class Company_Controller {
	JWT_security jwtService = new JWT_security();
	private final ServiceType_service serviceType_S;
	private final Role_service role_S;
	private final Supplier_service supplier_S;
	private final ServiceRequest_service req_S;


	public Company_Controller(ServiceType_service serviceType_S,
							  Role_service roleS,
							  Supplier_service supplier_S, ServiceRequest_service req_S) {
		this.serviceType_S = serviceType_S;

		this.role_S = roleS;
		this.supplier_S = supplier_S;
		this.req_S = req_S;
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

	@PostMapping("/suppliers/create-supplier")
	public ResponseEntity<?> createSupplier(@RequestBody SupplierDTO dto, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(0);
		Supplier newSupp = Converter.toSupplier(dto, company_id);
		return ResponseEntity.ok(supplier_S.createSupplier(newSupp));
	}

	@GetMapping("/suppliers/get-supplier/{id}")
	public ResponseEntity<?> getSupplier(@PathVariable(name="id") int id, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(supplier_S.getSupplier(id, company_id));
	}

	@GetMapping("/suppliers/get-suppliers/")
	public ResponseEntity<?> getSuppliers(HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(supplier_S.getAll(company_id));
	}

	@PutMapping("/suppliers/update-supplier/")
	public ResponseEntity<?> updateSupplier(@RequestBody SupplierDTO dto,
											@PathVariable(name="id") int id,
											HttpServletRequest request) throws SQLException{
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(id);
		Supplier updatedSupp = Converter.toSupplier(dto, company_id);
		return ResponseEntity.ok(supplier_S.updateSupplier(updatedSupp, company_id));
	}

	@DeleteMapping("/suppliers/delete-supplier/")
	public ResponseEntity<?> deleteSupplier(@PathVariable(name="id") int id, HttpServletRequest request) throws SQLException{
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		SupplierDTO dto = new SupplierDTO();
		dto.setId(id);
		dto.setName("");
		Supplier supp = Converter.toSupplier(dto, company_id);
		supplier_S.deleteSupplier(supp);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/roles/create-role")
	public ResponseEntity<?> createRole(@RequestBody RoleDTO dto, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(0);
		Role newRole = Converter.toRole(dto, company_id);
		return ResponseEntity.ok(role_S.createRole(newRole, company_id));
	}

	@GetMapping("/roles/get-role/{id}")
	public ResponseEntity<?> getRole(@PathVariable(name="id") int id, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(role_S.getRole(id, company_id));
	}

	@GetMapping("/roles/get-roles")
	public ResponseEntity<?> getRoles(HttpServletRequest request) throws SQLException{
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(role_S.getAll(company_id));
	}

	@PutMapping("/roles/update-role/{id}")
	public ResponseEntity<?> updateRole(@RequestBody RoleDTO dto,
										@PathVariable(name="id") int id,
										HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(id);
		Role updatedRole = Converter.toRole(dto, company_id);
		return ResponseEntity.ok(role_S.updateRole(updatedRole, company_id));
	}

	@DeleteMapping("/roles/delete-role/{id}")
	public ResponseEntity<?> deleteRole(@PathVariable(name="id") int id, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		RoleDTO dto = new RoleDTO();
		dto.setId(id);
		dto.setName("");
		Role role = Converter.toRole(dto, company_id);
		role_S.deleteRole(role);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/service-types/get-service-types")
	public ResponseEntity<?> serviceTypes_G(HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(serviceType_S.getAll(company_id));
	}

	@PostMapping("/service-types/create-service-type")
	public ResponseEntity<?> create_serviceType(@RequestBody ServiceTypeDTO dto, HttpServletRequest request){
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(0);
		ServiceType newType = Converter.toServiceType(dto, company_id);

		return ResponseEntity.ok(serviceType_S.createServiceType(newType));
	}

	@PutMapping("/service-types/update-service-type/{id}")
	public ResponseEntity<?> serviceTypes_P(HttpServletRequest request,
											@PathVariable(name="id") int id,
											@RequestBody ServiceTypeDTO dto) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(id);
		ServiceType updatedType = Converter.toServiceType(dto, company_id);

		return ResponseEntity.ok(serviceType_S.updateServiceType(updatedType, company_id));
	}

	@DeleteMapping("/service-types/delete-service-type/{id}")
	public ResponseEntity<?> delete_serviceType(HttpServletRequest request, @PathVariable(name = "id") int id){
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		Company company = new Company();
		company.setId(company_id);
		ServiceType serviceType = new ServiceType();
		serviceType.setId(id);
		serviceType.setCompany(company);

		serviceType_S.deleteServiceType(serviceType);

		return ResponseEntity.noContent().build();
	}
	//CONSERTAR NOME DESSA URL NO REACT/FRONT
	@GetMapping("/service-requests/get-service-requests")
	public ResponseEntity<?> getRequests(HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(req_S.getAll(company_id));
	}

	@GetMapping("/service-requests/get-service-request/{id}")
	public ResponseEntity<?> getRequest(HttpServletRequest request, @PathVariable(name = "id") int id) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		return ResponseEntity.ok(req_S.getRequest(id, company_id));
	}

	@PostMapping("/service-requests/create-service-request")
	public ResponseEntity<?> create_request(@RequestBody ServiceRequestDTO dto, HttpServletRequest request) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(0);
		Set<Integer> typesIds = dto.getServiceTypeIds();
		ServiceRequest req = Converter.toServiceRequest(dto, company_id);

		return ResponseEntity.ok(req_S.createRequest(req, typesIds, company_id));
	}

	@PutMapping("/service-requests/update-service-request/{id}")
	public ResponseEntity<?> update_request(HttpServletRequest request,
											@PathVariable(name="id") int id,
											@RequestBody ServiceRequestDTO dto) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		dto.setId(id);
		ServiceRequest req = Converter.toServiceRequest(dto, company_id);

		return ResponseEntity.ok(req_S.updateServiceRequest(req, company_id));
	}
	@PutMapping("/service-requests/delete-service-request/{id}")
	public ResponseEntity<?> delete_request(HttpServletRequest request, @PathVariable(name="id") int id) throws SQLException {
		int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
		Company company = new Company();
		company.setId(company_id);
		ServiceRequest req = new ServiceRequest();
		req.setId(id);
		req.setCompany(company);

		req_S.deleteServiceRequest(req);

		return ResponseEntity.noContent().build();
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


