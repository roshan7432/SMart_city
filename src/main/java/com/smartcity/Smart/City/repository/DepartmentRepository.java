package com.smartcity.Smart.City.repository;

import com.smartcity.Smart.City.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long>
{
   Optional<Department> findByCategory(String category);
}
