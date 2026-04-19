package supplygate_backend.security;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import supplygate_backend.rules.exceptions.AuthenticationFailedException;

import java.io.IOException;
import java.util.List;

public class AuthFilter extends OncePerRequestFilter {
	@Override
	protected void doFilterInternal(HttpServletRequest request,
									HttpServletResponse response,
									FilterChain filterChain) throws ServletException, IOException {

		JWT_security jwt_security = new JWT_security();
		String authHeader = request.getHeader("Authorization");
		String uri = request.getRequestURI();

		if(uri.equals("/api/login")){

			filterChain.doFilter(request, response);
			return;
		}

		try {
			String uncodedToken = authHeader.replace("Bearer ", "");
			DecodedJWT token = jwt_security.get_decodedToken(uncodedToken);
			String userType = token.getSubject();

			switch(userType){
				case "supplier" -> {

				}

				case "company" -> {
					Authentication authentication = new UsernamePasswordAuthenticationToken(
							0,
							null,
							List.of(new SimpleGrantedAuthority("AUTHENTICATED"))
					);

					SecurityContextHolder.getContext().setAuthentication(authentication);
					request.setAttribute("company_id", String.valueOf(token.getClaim("id")));
				}
				default -> {
					return;
				}
			}
		} catch (Exception e){
			throw new AuthenticationFailedException(e.getMessage());
			// !!! DIFERENCIAR OS TIPOS DE ERROS DE TOKEN PARA TRATÁ-LOS CADA UM A SUA MANEIRA !!!
		}
			System.out.println("auth filter");
		System.out.println(SecurityContextHolder.getContext().getAuthentication());


		filterChain.doFilter(request, response);

	}
}
