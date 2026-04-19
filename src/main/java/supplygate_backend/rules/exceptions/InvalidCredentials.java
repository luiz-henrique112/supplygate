package supplygate_backend.rules.exceptions;

public class InvalidCredentials extends RuntimeException {
	public InvalidCredentials(String message) {
		super(message);
	}
}
