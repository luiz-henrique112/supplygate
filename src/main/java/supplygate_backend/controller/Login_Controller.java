package supplygate_backend.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import kotlin.ParameterName;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import supplygate_backend.security.AuthService;
import supplygate_backend.models.dto.Login_DTO;

import java.sql.SQLException;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class Login_Controller {
	private final AuthService authService;

	public Login_Controller (AuthService authService){
		this.authService = authService;
	}


	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Login_DTO login, HttpServletResponse response) throws SQLException {
		System.out.println("login");
		Map<String, String> authResponse = authService.login(login);
		String token = authResponse.get("token");
		ResponseCookie cookie = ResponseCookie.from("accesstoken", token)
								.httpOnly(true)
								.secure(false)
								.domain("localhost")
								.path("/")
								.sameSite("Lax")
								.build();
		Map<String, String> body = Map.of("userType", authResponse.get("userType"));

		System.out.println( "  " + cookie.getPath() + "  " + cookie.getName() + "  " );
		return ResponseEntity.ok()
				.header(HttpHeaders.SET_COOKIE, cookie.toString())
				.body(body);
	}
}



