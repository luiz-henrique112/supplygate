package supplygate_backend.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "servicetypes")
public class ServiceType {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   @ManyToOne
   @JoinColumn(name = "company_id")
   private Company company;

   String name;
   String description;

   public ServiceType(){

   }

   public ServiceType(int id,
                      Company company,
                      String name,
                      String description){
       this.id = id;
       this.company = company;
       this.name = name;
       this.description = description;
   }

   public int getId(){
      return this.id;
   }
   public void setId(int id){
      this.id = id;
   }

  public int getCompanyId(){
      return company.getID();
   }
   public void setCompanyID(int company_id){
      company.setID(company_id);
   }

   public String getName(){
      return this.name;
   }
   public void setName(String name){
      this.name = name;
   }

   public String getDescription(){
      return description;
   }
   public void setDescription(String description){
      this.description = description;
   }

   public Company getCompany() {
      return company;
   }
   public void setCompany(Company newCompany) { company = newCompany;}
}
