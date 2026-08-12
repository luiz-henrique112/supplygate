package E2E;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import supplygate_backend.models.dto.Login_DTO;
import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.repository.service.ServiceType_repository;
import supplygate_backend.repository.user.Company_repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = supplygate_backend.SupplygateBackendApplication.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CompanyE2ETest {
	@Autowired
	private TestRestTemplate restReq;

	@Autowired
	private ServiceType_repository ST_repo;

	@Autowired
	private Company_repository C_repo;

	private String token;
	private Integer id;

	@BeforeEach
	void setup(){
		restReq.getRestTemplate().setRequestFactory(
				new HttpComponentsClientHttpRequestFactory()
		);

		token = authenticate();
	}

	@Test
	@Order(1)
	@DisplayName("Criando ST")
	void testCriacaoST(){
		ServiceTypeDTO dto = new ServiceTypeDTO();
		dto.setName("Testes automatizados");
		dto.setDescription("Testes automatizados");
		dto.setCompany_id(1);

		ResponseEntity<ServiceType> resp = restReq.exchange(
				"/api/company/service-types/create-service-type",
				HttpMethod.POST,
				httpWithToken(dto),
				ServiceType.class
		);

		ServiceType newType = resp.getBody();
		id = newType.getId();

		assertThat(resp.getStatusCode()).as("Não criou o ST").isEqualTo(HttpStatus.OK);
	}

	@Test
	@Order(2)
	@DisplayName("Update no ST")
	void testUpdateST(){
		ServiceTypeDTO dto = new ServiceTypeDTO();
		dto.setName("TESTE ATUALIZADO");
		dto.setDescription("TESTE ATUALIZADO");
		dto.setCompany_id(1);
		String url = "/api/company/service-types/update-service-type/" + id.toString();

		ResponseEntity<ServiceType> resp = restReq.exchange(
				url,
				HttpMethod.PUT,
				httpWithToken(dto),
				ServiceType.class
		);

		assertThat(resp.getStatusCode()).as("Erro no update").isEqualTo(HttpStatus.OK);
	}

	@Test
	@Order(4)
	@DisplayName("Deletando ST")
	void testDeleteST(){
		String url = "/api/company/service-types/delete-service-type/" + id.toString();

		ResponseEntity<ServiceType> resp = restReq.exchange(
				url,
				HttpMethod.DELETE,
				httpWithToken(null),
				ServiceType.class
		);

		assertThat(resp.getStatusCode()).as("Erro ao deletar").isEqualTo(HttpStatus.NO_CONTENT);
	}

	@Test
	@Order(3)
	@DisplayName("Pegando Service Type")
	void pegarServiceType(){
		ResponseEntity<Map<String, ServiceType>> resp = restReq.exchange(
				"/api/company/service-types/get-service-types",
				HttpMethod.GET,
				httpWithToken(null),
				new ParameterizedTypeReference<Map<String, ServiceType>>() {}
		);

		List<ServiceType> lista = new ArrayList<>(resp.getBody().values());
		for(ServiceType service : lista){
			System.out.println("\n\n Service type:\n" + service.getName() + "\n" + service.getDescription());
		}
		assertThat(!resp.getBody().isEmpty());
	}



	@Test
	@Order(5)
	@DisplayName("Testando a validação que primeiro vê se existe antes de dar update")
	void testarValidacaoUpdateST(){
		ServiceTypeDTO dto = new ServiceTypeDTO();
		dto.setName("");
		dto.setDescription("");
		dto.setCompany_id(1);

		ResponseEntity<ServiceType> resp = restReq.exchange(
				"/api/company/service-types/update-service-type/2",
				HttpMethod.PUT,
				httpWithToken(dto),
				ServiceType.class
		);

		assertThat(resp.getStatusCode()).as("A verificacao se primeiro existe pra depois atualizar falhou").isEqualTo(HttpStatus.NOT_FOUND);
	}

	private String authenticate() {
		Login_DTO dto = new Login_DTO();
		dto.setName("teste");
		dto.setEmail("teste@gmail.com");
		dto.setPassword("123123123");
		dto.setUserType("COMPANY");

		ResponseEntity<Void> resp = restReq.postForEntity("/api/login", dto, Void.class);

		return resp.getHeaders()
				.get("Set-Cookie")
				.stream()
				.filter(c -> c.startsWith("accesstoken="))
				.findFirst()
				.orElseThrow(() -> new RuntimeException("Cookie de token não encontrado"));
	}

	private <T> HttpEntity<T> httpWithToken(T body){
		HttpHeaders header = new HttpHeaders();
		header.add("Cookie",token);
		return new HttpEntity<>(body, header);
	}
}
