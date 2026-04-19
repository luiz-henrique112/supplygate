package supplygate_backend.models.entities;

public class Role {
   int id;
   int company_id;
   int serviceType_id;
   String name;

   public Role(int id, int company_id, int serviceType_id, String name){
      this.id = id;
      this.company_id = company_id;
      this.serviceType_id = serviceType_id;
      this.name = name;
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

   public int get_serviceTypeID(){
      return this.serviceType_id;
   }
   public void set_serviceTypeID(int serviceType_id){
      this.serviceType_id = serviceType_id;
   }

   public String getName(){
      return this.name;
   }
   public void setName(String name){
      this.name = name;
   }
}


