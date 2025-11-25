package com.example.hrms.controller;

import com.example.hrms.dto.LeaveRequestDto;
import com.example.hrms.model.LeaveRequest;
import com.example.hrms.model.User;
import com.example.hrms.service.LeaveRequestService;
import com.example.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private UserService userService;

    @PostMapping("/apply")
    public ResponseEntity<LeaveRequestDto> applyLeave(@RequestBody LeaveRequestDto leaveRequestDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        LeaveRequest leaveRequest = convertToEntity(leaveRequestDto);
        leaveRequest.setUserId(user.getId());
        leaveRequest.setManagerId(user.getManagerId());
        leaveRequest.setStatus("Pending");

        LeaveRequest newLeaveRequest = leaveRequestService.applyLeave(leaveRequest);
        return ResponseEntity.ok(convertToDto(newLeaveRequest));
    }

    @GetMapping("/my")
    public ResponseEntity<List<LeaveRequestDto>> getMyLeaveRequests() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        List<LeaveRequest> leaveRequests = leaveRequestService.getMyLeaveRequests(user.getId());
        List<LeaveRequestDto> leaveRequestDtos = leaveRequests.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(leaveRequestDtos);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<LeaveRequestDto>> getPendingLeaveRequests() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);
        List<LeaveRequest> leaveRequests;
        if ("MANAGER".equals(user.getRole())) {
            leaveRequests = leaveRequestService.getPendingLeaveRequestsForManager(user.getId());
        } else if ("ADMIN".equals(user.getRole())) {
            leaveRequests = leaveRequestService.getPendingLeaveRequestsForAdmin();
        } else {
            return ResponseEntity.status(403).build();
        }

        List<LeaveRequestDto> leaveRequestDtos = leaveRequests.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(leaveRequestDtos);
    }
    
    @PostMapping("/approve/{id}")
    public ResponseEntity<LeaveRequestDto> approveLeaveRequest(@PathVariable Long id, @RequestBody String remarks) {
        LeaveRequest leaveRequest = leaveRequestService.approveLeaveRequest(id, remarks);
        return ResponseEntity.ok(convertToDto(leaveRequest));
    }

    @PostMapping("/reject/{id}")
    public ResponseEntity<LeaveRequestDto> rejectLeaveRequest(@PathVariable Long id, @RequestBody String remarks) {
        LeaveRequest leaveRequest = leaveRequestService.rejectLeaveRequest(id, remarks);
        return ResponseEntity.ok(convertToDto(leaveRequest));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteLeaveRequest(@PathVariable Long id) {
        leaveRequestService.deleteLeaveRequest(id);
        return ResponseEntity.ok().build();
    }


    private LeaveRequestDto convertToDto(LeaveRequest leaveRequest) {
        LeaveRequestDto dto = new LeaveRequestDto();
        dto.setId(leaveRequest.getId());
        dto.setUserId(leaveRequest.getUserId());
        dto.setLeaveType(leaveRequest.getLeaveType());
        dto.setFromDate(leaveRequest.getFromDate());
        dto.setToDate(leaveRequest.getToDate());
        dto.setDays(leaveRequest.getDays());
        dto.setReason(leaveRequest.getReason());
        dto.setManagerId(leaveRequest.getManagerId());
        dto.setStatus(leaveRequest.getStatus());
        dto.setRemarks(leaveRequest.getRemarks());
        return dto;
    }

    private LeaveRequest convertToEntity(LeaveRequestDto dto) {
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setId(dto.getId());
        leaveRequest.setUserId(dto.getUserId());
        leaveRequest.setLeaveType(dto.getLeaveType());
        leaveRequest.setFromDate(dto.getFromDate());
        leaveRequest.setToDate(dto.getToDate());
        leaveRequest.setDays(dto.getDays());
        leaveRequest.setReason(dto.getReason());
        leaveRequest.setManagerId(dto.getManagerId());
        leaveRequest.setStatus(dto.getStatus());
        leaveRequest.setRemarks(dto.getRemarks());
        return leaveRequest;
    }
}
