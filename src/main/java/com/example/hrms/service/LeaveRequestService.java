package com.example.hrms.service;

import com.example.hrms.model.LeaveRequest;
import com.example.hrms.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    public LeaveRequest applyLeave(LeaveRequest leaveRequest) {
        // TODO: Add validation for overlapping dates
        return leaveRequestRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getMyLeaveRequests(Long userId) {
        return leaveRequestRepository.findByUserId(userId);
    }

    public List<LeaveRequest> getPendingLeaveRequestsForManager(Long managerId) {
        return leaveRequestRepository.findByManagerIdAndStatus(managerId, "Pending");
    }
    
    public List<LeaveRequest> getPendingLeaveRequestsForAdmin() {
        return leaveRequestRepository.findByStatus("Pending");
    }

    public LeaveRequest approveLeaveRequest(Long leaveRequestId, String remarks) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        leaveRequest.setStatus("Approved");
        leaveRequest.setRemarks(remarks);
        // TODO: Add logic to deduct entitlement
        return leaveRequestRepository.save(leaveRequest);
    }

    public LeaveRequest rejectLeaveRequest(Long leaveRequestId, String remarks) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        leaveRequest.setStatus("Rejected");
        leaveRequest.setRemarks(remarks);
        return leaveRequestRepository.save(leaveRequest);
    }

    public void deleteLeaveRequest(Long leaveRequestId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        if (!"Pending".equals(leaveRequest.getStatus())) {
            throw new RuntimeException("Only pending leave requests can be deleted");
        }
        // TODO: Add logic to refund entitlement if necessary
        leaveRequestRepository.deleteById(leaveRequestId);
    }
}
