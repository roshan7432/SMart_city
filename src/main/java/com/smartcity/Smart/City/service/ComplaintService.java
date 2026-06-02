package com.smartcity.Smart.City.service;

import com.smartcity.Smart.City.entity.Complaint;
import com.smartcity.Smart.City.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public Complaint saveComplaint(Complaint complaint) {
        if (complaint.getCreatedAt() == null) {
            complaint.setCreatedAt(LocalDateTime.now());
        }
        if (complaint.getStatus() == null) {
            complaint.setStatus("SUBMITTED");
        }
        return complaintRepository.save(complaint);
    }

    public List<Complaint> findAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> findComplaintById(Long id) {
        return complaintRepository.findById(id);
    }

    public List<Complaint> findComplaintsByCitizenId(Long citizenId) {
        return complaintRepository.findByCitizenId(citizenId);
    }

    public Long countTodayComplaints() {

        LocalDateTime startOfDay =
                LocalDateTime.now().toLocalDate().atStartOfDay();

        LocalDateTime endOfDay =
                startOfDay.plusDays(1);

        return complaintRepository.countTodayComplaints(
                startOfDay,
                endOfDay
        );
    }
    
    public List<Object[]> countComplaintsGroupedByStatus() {
        return complaintRepository.countComplaintsGroupedByStatus();
    }
    
    public List<Object[]> countComplaintsGroupedByDepartment() {
        return complaintRepository.countComplaintsGroupedByDepartment();
    }
}
