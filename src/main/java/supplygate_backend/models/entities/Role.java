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

   public Role(int id, int serviceTypes, String name){
      this.id = id;
      this.serviceTypes = serviceTypes;
      this.name = name;
   }

   public int getId(){
      return this.id;
   }
   public void setId(int id){
      this.id = id;
   }

   /*public int get_companyID(){
      return this.company_id;
   }
   public void set_companyID(int company_id){
      this.company_id = company_id;
   }*/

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


