
package supplygate_backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		System.out.println("Security filter");

		return http

				.csrf(csrf -> csrf.disable())
				.sessionManagement(session ->
						session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				)
				.formLogin(form -> form.disable())
				.httpBasic(basic -> basic.disable())
				.cors(Customizer.withDefaults())
				.authorizeHttpRequests(auth -> {
							auth.requestMatchers("/api/login")
									.permitAll()
									.anyRequest().authenticated();

							/*auth.requestMatchers(HttpMethod.OPTIONS)
									.permitAll()
									.anyRequest()
									.authenticated();*/
						}
				)
				.addFilterBefore(
						new AuthFilter(),
						UsernamePasswordAuthenticationFilter.class
				)
				.exceptionHandling(ex -> ex
						.authenticationEntryPoint(new CustomAuthEntryPoint())
				)


				.build();
	}
}

