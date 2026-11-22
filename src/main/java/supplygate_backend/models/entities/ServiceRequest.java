package supplygate_backend.models.entities;


import jakarta.persistence.*;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Entity
public class ServiceRequest {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   @ManyToOne
   @JoinColumn(name = "company_id")
   private Company company;

   @ManyToMany(mappedBy = "serviceType_requests")
   private Set<ServiceType> types;

   private Status status;
   private String name;
   private String description;

   public ServiceRequest(int id,
                         Company company,
                         Set<ServiceType> types,
                         Status status,
                         String name,
                         String description) {
      this.id = id;
      this.company = company;
      this.types = types;
      this.status = status;
      this.name = name;
      this.description = description;
   }

  public ServiceRequest() {
   }

   public int getId() {
      return this.id;
   }

   public void setId(int id) {
      this.id = id;
   }

   public Company getCompany() {
      return this.company;
   }

   public void setCompany(Company company) {
      this.company = company;
   }

   public int getCompanyId() {
      return this.company.getId();
   }

   public void setCompanyId(int company_id) {
      this.company.setId(company_id);
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Set<ServiceType> getServiceTypes() {
      return types;
   }

   public void setServiceTypes(Set<ServiceType> serviceTypes) {
      this.types = serviceTypes;
   }


   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getStatus() {
      return status.getStatus();
   }
   public void setStatus(Status newStatus){
      this.status = newStatus;
   }
}


enum Status {
      OPEN("OPEN"),
      IN_PROGRESS("IN_PROGRESS"),
      COMPLETED("COMPLETED"),
      CANCELLED("CANCELLED");

      private final String status;

      Status(String status) {
         this.status = status;
      }

      public String getStatus() {
         return this.status;
      }
}

