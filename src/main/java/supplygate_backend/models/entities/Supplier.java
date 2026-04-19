package supplygate_backend.models.entities;

public class Supplier {
   int id;
   int company_id;
   int role_id;
   String name;
   String email;
   String password;

   public Supplier (int id, int company_id, int role_id, String name, String email, String password){
      this.id = id;
      this.company_id = company_id;
      this.role_id = role_id;
      this.name = name;
      this.email = email;
      this.password = password;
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

   public int get_roleID(){
      return this.role_id;
   }
   public void set_roleID(int role_id){
      this.role_id = role_id;
   }

   public String get_name(){
      return this.name;
   }
   public void set_name(String name){
      this.name = name;
   }
   
   public String get_email(){
      return this.email;
   }
   public void set_email(String email){
      this.email = email;
   }

   public String get_password(){
      return this.password;
   }
   public void set_password(String password){
      this.password = password;
   }
}
