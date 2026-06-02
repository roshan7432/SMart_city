package com.smartcity.Smart.City.config;

import com.smartcity.Smart.City.entity.Department;
import com.smartcity.Smart.City.entity.Role;
import com.smartcity.Smart.City.repository.DepartmentRepository;
import com.smartcity.Smart.City.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) throws Exception {
        seedRoles();
        seedDepartments();
    }

    private void seedRoles() {
        List<String> roles = Arrays.asList("CITIZEN", "OFFICER", "ADMIN");
        for (String roleName : roles) {
            if (roleRepository.findByName(roleName).isEmpty()) {
                Role role = new Role();
                role.setName(roleName);
                roleRepository.save(role);
            }
        }
    }

    private void seedDepartments() {
        List<String> categories = Arrays.asList("Roads", "Water", "Electricity", "Garbage");
        for (String category : categories) {
            if (departmentRepository.findByCategory(category).isEmpty()) {
                Department dept = new Department();
                dept.setName(category + " Department");
                dept.setCategory(category);
                departmentRepository.save(dept);
            }
        }
    }
}
