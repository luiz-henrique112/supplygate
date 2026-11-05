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

   public int getId(){
      return this.id;
   }
   public void setId(int id){
      this.id = id;
   }

   public String getName(){
      return this.name;
   }
   public void setName(String name){
      this.name = name;
   }
   
   public String getEmail(){
      return this.email;
   }
   public void setEmail(String email){
      this.email = email;
   }

   public String getPassword(){
      return this.password;
   }
   public void setPassword(String password){
      this.password = password;
   }
}
