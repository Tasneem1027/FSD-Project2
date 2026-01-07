package com.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dept_code", nullable = false, unique = true)
    private String deptCode;

    @Column(nullable = false)
    private String name;

    @Column(name = "yearly_budget", nullable = false)
    private BigDecimal yearlyBudget;

    @OneToMany(mappedBy = "department")
    private List<Employee> employees;

    @OneToMany(mappedBy = "department")
    private List<Invoice> invoices;

    public Department() {}

    public Department(String deptCode, String name, BigDecimal yearlyBudget) {
        this.deptCode = deptCode;
        this.name = name;
        this.yearlyBudget = yearlyBudget;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDeptCode() { return deptCode; }
    public void setDeptCode(String deptCode) { this.deptCode = deptCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getYearlyBudget() { return yearlyBudget; }
    public void setYearlyBudget(BigDecimal yearlyBudget) { this.yearlyBudget = yearlyBudget; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Invoice> getInvoices() { return invoices; }
    public void setInvoices(List<Invoice> invoices) { this.invoices = invoices; }
}