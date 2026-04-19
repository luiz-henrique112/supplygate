package supplygate_backend.rules.exceptions;

import org.springframework.security.core.AuthenticationException;

public class AuthenticationFailedException
extends AuthenticationException {
	public AuthenticationFailedException
			(String message) {
		super(message);
	}
}
