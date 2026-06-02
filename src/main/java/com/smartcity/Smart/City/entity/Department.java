package com.smartcity.Smart.City.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="departments", indexes = {
        @Index(name = "idx_department_category", columnList = "category")
})
public class Department
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
   private Long id;
   private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<User> getOfficers() {
        return officers;
    }

    public void setOfficers(List<User> officers) {
        this.officers = officers;
    }

    private String category;
    
    @OneToMany(mappedBy = "department")
   private List<User> officers;
}
