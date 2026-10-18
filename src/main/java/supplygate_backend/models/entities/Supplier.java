package supplygate_backend.models.entities;

import jakarta.persistence.*;

import java.util.Set;


@Entity
@Table(name = "suppliers")
public class Supplier {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   @ManyToOne
   @JoinColumn(name = "company_id")
   private Company company;

   @ManyToMany
   @JoinTable(
           name = "supplier_roles",
           joinColumns = @JoinColumn(name = "supplier_id"),
           inverseJoinColumns = @JoinColumn(name = "role_id"))
   private Set<Role> roles;
   String name;
   String email;
   String password;

   public Supplier (int id, Set<Role> roles, Company company, String name, String email, String password){
      this.id = id;
      this.company = company;
      this.roles = roles;
      this.name = name;
      this.email = email;
      this.password = password;
   }

   public int getId(){
      return this.id;
   }
   public void setId(int id){
      this.id = id;
   }

   public Company getCompany() {
      return this.company;
   }

   public void setCompany(Company company) {
      this.company = company;
   }

   public int getCompanyId(){
      return this.company.getId();
   }
   public void setCompany_id(int company_id){
      this.company.setId(company_id);
   }

   public String getName(){
      return this.name;
   }
   public void set_name(String name){
      this.name = name;
   }
   
   public String getEmail(){
      return this.email;
   }
   public void set_email(String email){
      this.email = email;
   }

   public String getPassword(){
      return this.password;
   }
   public void set_password(String password){
      this.password = password;
   }
}
