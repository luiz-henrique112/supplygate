package supplygate_backend.models.entities;


import jakarta.persistence.Entity;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Repository;

public class ServiceRequest {

   int id;
   int company_id;
   int serviceType_id;

   String name;
   String description;

   public ServiceRequest(int id, int company_id, int serviceType_id, int role_id, String name, String description){
      this.id = id;
      this.company_id = company_id;
      //this.role_id = role_id;                    !!!!!! Isso vai ser pra caso se eu for implementar uma lista de roles que cada supplygate_backend.service é visível, sendo que só vou ver quais roles tem o supplygate_backend.service type igual ao do supplygate_backend.service
      this.serviceType_id = serviceType_id;
      this.name = name;
      this.description = description;
   }

   public int getID(){
      return this.id;
   }
   public void setID(int id){
      this.id = id;
   }

   public int getCompanyID(){
      return this.company_id;
   }
   public void setCompanyID(int company_id){
      this.company_id = company_id;
   }

   /*public int get_roleID(){
      return this.role_id;
   }
   public void set_roleID(int role_id){
      this.role_id = role_id;
   }*/

   public int get_serviceTypeID(){
      return this.serviceType_id;
   }
   public void set_serviceTypeID(int serviceType_id){
      this.serviceType_id = serviceType_id;
   }

   public String get_name(){
      return this.name;
   }
   public void set_name(String name){
      this.name = name;
   }

   public String get_description(){
      return this.description;
   }
   public void set_description(String description){
      this.description = description;
   }
}
