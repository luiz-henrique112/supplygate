package supplygate_backend.security;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.filter.OncePerRequestFilter;

import supplygate_backend.rules.exceptions.AuthenticationFailedException;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;


public class AuthFilter extends OncePerRequestFilter {
	@Override
	protected void doFilterInternal(HttpServletRequest request,
									HttpServletResponse response,
									FilterChain filterChain) throws ServletException, IOException {

		JWT_security jwt_security = new JWT_security();
		String uri = request.getRequestURI();

		if(uri.equals("/api/login") || request.getMethod().equals("OPTIONS")){

			filterChain.doFilter(request, response);
			return;
		}

		try {
			Cookie[] cookies = request.getCookies();
			Cookie cookie = cookies[0];
			String uncodedToken = cookie.getValue();
			DecodedJWT token = jwt_security.get_decodedToken(uncodedToken);
			System.out.println(uncodedToken + "   " + cookies.toString());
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

					request.setAttribute("company_id", String.valueOf(token.getClaim("id")));
					SecurityContextHolder.getContext().setAuthentication(authentication);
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
