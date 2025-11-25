package com.example.hrms.repository;

import com.example.hrms.model.WfhRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WfhRequestRepository extends JpaRepository<WfhRequest, Long> {
    List<WfhRequest> findByUserId(Long userId);
    List<WfhRequest> findByManagerIdAndStatus(Long managerId, String status);
    List<WfhRequest> findByUserIdAndFromDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
}
