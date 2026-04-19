package supplygate_backend.controller;

import kotlin.ParameterName;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import supplygate_backend.security.AuthService;
import supplygate_backend.models.dto.Login_DTO;

import java.sql.SQLException;

@RestController
@RequestMapping("/api")
public class Login_Controller {

	private final AuthService authService = new AuthService();


	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Login_DTO login) throws SQLException {
		System.out.println("login");
		return ResponseEntity.ok(authService.login(login));
	}
}



