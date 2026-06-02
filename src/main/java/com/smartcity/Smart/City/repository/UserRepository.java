package com.smartcity.Smart.City.repository;

import com.smartcity.Smart.City.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long>
{

    List<User> findByEmail(String email);

    List<User> findByDepartmentId(Long departmentId);

    @Query("""
        SELECT u FROM User u
        LEFT JOIN Complaint c 
            ON c.assignedOfficer.id = u.id 
            AND c.status IN ('SUBMITTED','IN_PROGRESS')
        WHERE u.department.id = :deptId
        GROUP BY u
        ORDER BY COUNT(c.id) ASC
    """)
    List<User> findOfficersOrderByActiveComplaintCount(@Param("deptId") Long deptId);
}
