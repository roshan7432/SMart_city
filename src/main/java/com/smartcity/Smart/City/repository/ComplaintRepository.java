package com.smartcity.Smart.City.repository;

import com.smartcity.Smart.City.entity.Complaint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {


    List<Complaint> findByCitizenId(Long citizenId);


    List<Complaint> findByAssignedOfficerId(Long officerId);

    Page<Complaint> findByDepartmentId(Long departmentId, Pageable pageable);


    Page<Complaint> findByStatus(String status, Pageable pageable);


    @Query("""
        SELECT c FROM Complaint c
        WHERE c.status IN ('SUBMITTED','IN_PROGRESS')
        AND c.slaDeadline < :now
    """)
    List<Complaint> findOverdueComplaints(@Param("now") LocalDateTime now);


    @Query("""
        SELECT c FROM Complaint c
        LEFT JOIN FETCH c.citizen
        LEFT JOIN FETCH c.department
        LEFT JOIN FETCH c.assignedOfficer
        WHERE c.id = :id
    """)
    Optional<Complaint> findByIdWithRelations(@Param("id") Long id);


    @Query("""
        SELECT c.status, COUNT(c)
        FROM Complaint c
        GROUP BY c.status
    """)
    List<Object[]> countComplaintsGroupedByStatus();


    @Query("""
        SELECT c.department.name, COUNT(c)
        FROM Complaint c
        GROUP BY c.department.name
    """)
    List<Object[]> countComplaintsGroupedByDepartment();


    @Query("""
    SELECT COUNT(c)
    FROM Complaint c
    WHERE c.createdAt >= :startOfDay
    AND c.createdAt < :endOfDay
""")
    Long countTodayComplaints(
            @Param("startOfDay") LocalDateTime startOfDay,
            @Param("endOfDay") LocalDateTime endOfDay
    );
}
