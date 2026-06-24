package supplygate_backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import supplygate_backend.rules.exceptions.AuthenticationFailedException;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.rules.exceptions.InvalidCredentials;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(InvalidCredentials.class)
	public ResponseEntity<?> login(InvalidCredentials e){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
				"error", e.getMessage()
		));
	}

	@ExceptionHandler(AuthenticationFailedException.class)
	public ResponseEntity<?> dashboard(AuthenticationFailedException e){
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
				"error", e.getMessage()
		));
	}

	@ExceptionHandler(ElementNotFound.class)
	public ResponseEntity<?>updateServiceType(ElementNotFound e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
				"error", e.getMessage()
		));
	}
}
