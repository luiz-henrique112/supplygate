package supplygate_backend.service;

import supplygate_backend.models.dto.serviceType_dto.ServiceTypeDTO;
import supplygate_backend.models.entities.Company;
import supplygate_backend.models.entities.ServiceType;

public class Converter {
	public Converter(){

	}

	public static ServiceType toServiceType(ServiceTypeDTO dto, int company_id){
		Company company =  new Company(company_id, null, null, null);
		ServiceType convertedType = new ServiceType();

		convertedType.setName(dto.getName());
		convertedType.setDescription(dto.getDescription());
		convertedType.setCompany(company);
		convertedType.setId(dto.getId());

		return convertedType;
	}


}
