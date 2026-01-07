package com.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_code", nullable = false, unique = true)
    private String empCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "dept_id", nullable = false)
    private Department department;

    @OneToMany(mappedBy = "createdBy")
    private List<Invoice> createdInvoices;

    @OneToMany(mappedBy = "approvedBy")
    private List<Invoice> approvedInvoices;

    public Employee() {}

    public Employee(String empCode, String name, String email, Department department) {
        this.empCode = empCode;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmpCode() { return empCode; }
    public void setEmpCode(String empCode) { this.empCode = empCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public List<Invoice> getCreatedInvoices() { return createdInvoices; }
    public void setCreatedInvoices(List<Invoice> createdInvoices) { this.createdInvoices = createdInvoices; }

    public List<Invoice> getApprovedInvoices() { return approvedInvoices; }
    public void setApprovedInvoices(List<Invoice> approvedInvoices) { this.approvedInvoices = approvedInvoices; }
}