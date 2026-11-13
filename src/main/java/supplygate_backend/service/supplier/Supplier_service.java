package supplygate_backend.service.supplier;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletRequest;
import supplygate_backend.models.dto.supplier_dto.SupplierDTO;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.models.entities.Supplier;
import supplygate_backend.repository.user.Supplier_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;
import supplygate_backend.service.Converter;

import java.net.http.HttpRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class Supplier_service {
   private Supplier_repository repo;

   public Supplier_service(Supplier_repository repo){
      this.repo = repo;
   }

   public Map<Integer, SupplierDTO> getAll(int company_id) {
      Map<Integer, SupplierDTO> response = new HashMap<>();
      List<Supplier> supps = repo.findAllByCompany_id(company_id);

      for(Supplier sup : supps){
         SupplierDTO dto = Converter.toSupplierDTO(sup);
         response.put(dto.getId(), dto);
      }
      return response;
   }

   public SupplierDTO getSupplier(int company_id, int id){
      Supplier supp = repo.findByIdAndCompany_id(id, company_id)
              .orElseThrow(() -> new ElementNotFound("Supplier não encontrada"));
      SupplierDTO dto = Converter.toSupplierDTO(supp);
      return dto;
   }

   public SupplierDTO createSupplier(Supplier newSupp){
      Supplier createdSupp = repo.save(newSupp);
      SupplierDTO dto = Converter.toSupplierDTO(createdSupp);
      return dto;
   }

   @ExistsInDB(repository = Supplier_repository.class, method = "findByIdAndCompany_id")
   public SupplierDTO updateSupplier(Supplier updatedSupp){
      Supplier newSupp = repo.save(updatedSupp);
      SupplierDTO dto = Converter.toSupplierDTO(newSupp);
      return dto;
   }

   @Transactional
   @ExistsInDB(repository = Supplier_repository.class, method = "findByIdAndCompany_id")
   public void deleteSupplier(Supplier supp){
      int id = supp.getId();
      int company_id = supp.getCompanyId();
      repo.deleteByIdCompany_id(id, company_id);
   }

   private Supplier getSupplierData(Supplier supp, int company_id){
      Supplier DBSupp = repo.findByIdAndCompany_id(supp.getId(), company_id)
              .orElseThrow(() -> new ElementNotFound("Supplier não encontrada"));

      String name = DBSupp.getName();
      int id = DBSupp.getId();
      Set<Role> roles = DBSupp.getRoles();

      supp.setId(id);
      supp.setName(name);
      supp.setRoles(roles);
      return supp;
   }

}