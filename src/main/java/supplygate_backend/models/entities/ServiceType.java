package supplygate_backend.models.entities;

import jakarta.persistence.*;

import java.util.Set;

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

    @ManyToMany
    @JoinTable(
            name = "serviceType_roles",
            joinColumns = @JoinColumn(name = "serviceType_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;

    @ManyToMany
    @JoinTable(
            name = "serviceType_requests",
            joinColumns = @JoinColumn(name = "serviceType_id"),
            inverseJoinColumns = @JoinColumn(name = "request_id"))
    private Set<ServiceRequest> reqs;

   public ServiceType(){

   }

   public ServiceType(int id,
                      Company company,
                      Set<Role> roles,
                      Set<ServiceRequest> reqs,
                      String name,
                      String description){
       this.id = id;
       this.company = company;
       this.roles = roles;
       this.reqs = reqs;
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
      return company.getId();
   }
   public void setCompanyId(int company_id){
      company.setId(company_id);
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

    public Set<ServiceRequest> getReqs(){
       return this.reqs;
    }
    public void setReqs(Set<ServiceRequest> reqs) {
        this.reqs = reqs;
    }

    public Set<Role> getRoles() {
        return this.roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
