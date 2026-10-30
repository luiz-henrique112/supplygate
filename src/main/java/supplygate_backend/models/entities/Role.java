package supplygate_backend.models.entities;

import jakarta.persistence.*;

import java.util.Set;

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
   private Set<Role> roles;
   int serviceTypes;
   String name;

   public Role(int id, int serviceTypes, String name, Company company){
      this.id = id;
      this.serviceTypes = serviceTypes;
      this.name = name;
      this.company = company;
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
   public void setCompanyID(int company_id){
      this.company.setId(company_id);
   }

   public int get_serviceTypeID(){
      return this.serviceTypes;
   }
   public void set_serviceTypeID(int serviceType_id){
      this.serviceTypes = serviceType_id;
   }

   public String getName(){
      return this.name;
   }
   public void setName(String name){
      this.name = name;
   }
}


