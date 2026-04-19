package supplygate_backend.models.entities;

public class ServiceType {
   int id;
   int company_id;
   String name;
   String description;

   public ServiceType(int id, int company_id, String name, String description){
      this.id = id;
      this.company_id = company_id;
      this.name = name;
      this.description = description;
   }

   public int getID(){
      return this.id;
   }
   public void setID(int id){
      this.id = id;
   }

   public int get_companyID(){
      return this.company_id;
   }
   public void set_companyID(int company_id){
      this.company_id = company_id;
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
