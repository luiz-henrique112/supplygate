package supplygate_backend.models.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @ManyToMany(mappedBy = "reqs")
    private Set<ServiceType> types = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 1000)
    private String description;

    public ServiceRequest(int id,
                          Company company,
                          Set<ServiceType> types,
                          Status status,
                          String name,
                          String description) {
        this.id = id;
        this.company = company;
        this.types = types;
        this.status = status;
        this.name = name;
        this.description = description;
    }

    public ServiceRequest() {
    }

    // Mantém os dois lados em sincronia. O vínculo só é gravado porque
    // type.getReqs() (lado dono) recebe a request.
    // Use com o type carregado dentro de uma transação (@Transactional).
    public void addType(ServiceType type) {
        this.types.add(type);
        type.getReqs().add(this);
    }

    public void removeType(ServiceType type) {
        this.types.remove(type);
        type.getReqs().remove(this);
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Company getCompany() {
        return this.company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public int getCompanyId() {
        return this.company.getId();
    }

    public void setCompanyId(int company_id) {
        if (this.company == null) {
            this.company = new Company();
        }
        this.company.setId(company_id);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<ServiceType> getServiceTypes() {
        return this.types;
    }

    public void setServiceTypes(Set<ServiceType> serviceTypes) {
        this.types = serviceTypes;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status newStatus) {
        this.status = newStatus;
    }
}