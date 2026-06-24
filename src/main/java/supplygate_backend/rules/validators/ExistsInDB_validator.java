package supplygate_backend.rules.validators;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;

@Aspect
@Component
public class ExistsInDB_validator {
	private final ApplicationContext context;

	public ExistsInDB_validator(ApplicationContext context){
		this.context = context;
	}

	@Before("@annotation(existsInDB)")
	public void validate(JoinPoint joinPoint, ExistsInDB existsInDB) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
		Object repo = context.getBean(existsInDB.repository());
		Optional<?> element = getObject(joinPoint, repo);

		if(element.isEmpty()){
			throw new ElementNotFound("Element not found");
		}

		//!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=
		//!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=
		//    FAZER ESSA ANOTAÇÃO VIRAR UNIVERSAL/ PARA TODAS AS ENTIDADES
		//!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=
		//!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=!=
	}

	private static Optional<?> getObject(JoinPoint joinPoint, Object repo) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		String method = "findByIdAndCompany_id";
		Object[] args = joinPoint.getArgs();
		Object newElement = args[0];
		Class<?> newElementClass = args[0].getClass();

		Method getId = newElementClass.getMethod("getId");
		Method getCompany_id = newElementClass.getMethod("getCompanyId");

		int id = (int) getId.invoke(newElement);
		int company_id = (int) getCompany_id.invoke(newElement);

		Method findByIdAndCompany_id = repo.getClass().getMethod(method, int.class, int.class);
		Optional<?> element = (Optional<?>) findByIdAndCompany_id.invoke(repo, id, company_id);
		return element;
	}
}
