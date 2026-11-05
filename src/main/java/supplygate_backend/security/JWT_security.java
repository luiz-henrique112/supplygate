package supplygate_backend.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.github.cdimascio.dotenv.Dotenv;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.Supplier;

import java.util.Date;

public class JWT_security {
	private final Algorithm algorithm;

	public JWT_security() {
		String secret = Dotenv.load().get("SECRET_KEY");
		this.algorithm = Algorithm.HMAC256(secret);
	}

	public String generateToken_company(Company company) {
		return JWT.create()
				.withSubject("company")
				.withClaim("id", company.getId())
				.withClaim("name", company.getName())
				.withClaim("email", company.getEmail())
				.withClaim("password", company.getPassword())
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				.sign(algorithm);
	}

	public String generateToken_supplier(Supplier supplier) {
		return JWT.create()
				.withSubject("supplier")
				.withClaim("id", supplier.getId())
				.withClaim("company_id", supplier.getCompanyId())
				.withClaim("name", supplier.getName())
				.withClaim("email", supplier.getEmail())
				.withClaim("password", supplier.getPassword())
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				.sign(algorithm);
	}

	public DecodedJWT get_decodedToken(String token){
		return JWT.require(algorithm)
				.build()
				.verify(token);
	}
}
