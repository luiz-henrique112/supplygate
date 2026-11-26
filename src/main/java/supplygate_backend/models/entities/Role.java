package supplygate_backend.models.entities;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   @ManyToOne
   @JoinColumn(name = "company_id")
   private Company company;

   @ManyToMany(mappedBy = "supplier_roles")
   private Set<Supplier> suppliers;

   @ManyToMany(mappedBy = "serviceType_roles")
   private Set<ServiceType> types;
   String name;

   public Role(int id, Set<ServiceType> types, String name, Company company){
      this.id = id;
      this.types = types;
      this.name = name;
      this.company = company;
   }

   public Role(){
   }

   public int getId(){
      return this.id;
   }
   public void setId(int id){
      this.id = id;
   }

   public int getCompanyID(){
      return this.company.getId();
   }
   public void setCompanyId(int company_id){
      this.company.setId(company_id);
   }

   public String getName(){
      return this.name;
   }
   public void setName(String name){
      this.name = name;
   }

   public Set<ServiceType> getServiceTypes() { return types;}
   public void setServiceTypes(Set<ServiceType> serviceTypes) { this.types = serviceTypes; }

   public Company getCompany(){
      return this.company;
   }
   public void setCompany(Company company) {
      this.company = company;
   }
}


