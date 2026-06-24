package supplygate_backend.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String email;
   private String name;
   private String password;

   public Company(int id, String name, String email, String password){
      this.id = id;
      this.name = name;
      this.email = email;
      this.password = password;
   }

   public Company(){

   }

   public int getID(){
      return this.id;
   }
   public void setID(int id){
      this.id = id;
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
