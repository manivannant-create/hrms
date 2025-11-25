package com.example.hrms.controller;

import com.example.hrms.dto.WfhRequestDto;
import com.example.hrms.model.User;
import com.example.hrms.model.WfhRequest;
import com.example.hrms.service.UserService;
import com.example.hrms.service.WfhRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/wfh")
public class WfhController {

    @Autowired
    private WfhRequestService wfhRequestService;

    @Autowired
    private UserService userService;

    @PostMapping("/apply")
    public ResponseEntity<WfhRequestDto> applyWfh(@RequestBody WfhRequestDto wfhRequestDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        WfhRequest wfhRequest = convertToEntity(wfhRequestDto);
        wfhRequest.setUserId(user.getId());
        wfhRequest.setManagerId(user.getManagerId());
        wfhRequest.setStatus("Pending");

        WfhRequest newWfhRequest = wfhRequestService.applyWfh(wfhRequest);
        return ResponseEntity.ok(convertToDto(newWfhRequest));
    }

    @GetMapping("/my")
    public ResponseEntity<List<WfhRequestDto>> getMyWfhRequests() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        List<WfhRequest> wfhRequests = wfhRequestService.getMyWfhRequests(user.getId());
        List<WfhRequestDto> wfhRequestDtos = wfhRequests.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(wfhRequestDtos);
    }

    private WfhRequestDto convertToDto(WfhRequest wfhRequest) {
        WfhRequestDto dto = new WfhRequestDto();
        dto.setId(wfhRequest.getId());
        dto.setUserId(wfhRequest.getUserId());
        dto.setFromDate(wfhRequest.getFromDate());
        dto.setToDate(wfhRequest.getToDate());
        dto.setDays(wfhRequest.getDays());
        dto.setReason(wfhRequest.getReason());
        dto.setManagerId(wfhRequest.getManagerId());
        dto.setStatus(wfhRequest.getStatus());
        dto.setRemarks(wfhRequest.getRemarks());
        return dto;
    }

    private WfhRequest convertToEntity(WfhRequestDto dto) {
        WfhRequest wfhRequest = new WfhRequest();
        wfhRequest.setId(dto.getId());
        wfhRequest.setUserId(dto.getUserId());
        wfhRequest.setFromDate(dto.getFromDate());
        wfhRequest.setToDate(dto.getToDate());
        wfhRequest.setDays(dto.getDays());
        wfhRequest.setReason(dto.getReason());
        wfhRequest.setManagerId(dto.getManagerId());
        wfhRequest.setStatus(dto.getStatus());
        wfhRequest.setRemarks(dto.getRemarks());
        return wfhRequest;
    }
}
