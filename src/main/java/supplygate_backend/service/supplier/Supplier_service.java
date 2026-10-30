package supplygate_backend.service.supplier;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletRequest;
import supplygate_backend.models.entities.Role;
import supplygate_backend.models.entities.ServiceType;
import supplygate_backend.models.entities.Supplier;
import supplygate_backend.repository.user.Supplier_repository;
import supplygate_backend.rules.annotations.ExistsInDB;
import supplygate_backend.rules.exceptions.ElementNotFound;

import java.net.http.HttpRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Supplier_service {
   private Supplier_repository repo;

   public Supplier_service(Supplier_repository repo){
      this.repo = repo;
   }

   public Map<Integer, Supplier> getAll(HttpServletRequest request) {
      Map<Integer, Supplier> response = new HashMap<>();
      int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
      List<Supplier> supps = repo.findAllByCompany_id(company_id);

      for(Supplier sup : supps){
         response.put(sup.getId(), sup);
      }

      return response;

   }

   public Supplier getSupplier(HttpServletRequest request, int id){
      int company_id = Integer.parseInt((String) request.getAttribute("company_id"));
      return repo.findByIdAndCompany_id(id, company_id)
              .orElseThrow(() -> new ElementNotFound("Supplier não encontrada"));

   }

   public Supplier createSupplier(Supplier newSupp){
      Supplier createdSupp = repo.save(newSupp);
      return createdSupp;
   }

   @ExistsInDB(repository = Supplier_repository.class, method = "findByIdAndCompany_id")
   public Supplier updateSupplier(Supplier updatedSupp){
      Supplier newSupp = repo.save(updatedSupp);
      return newSupp;
   }

   @Transactional
   @ExistsInDB(repository = Supplier_repository.class, method = "findByIdAndCompany_id")
   public void deleteSupplier(int id){
      repo.deleteByIdCompany_id(id);
   }

}