package com.example.hrms.controller;

import com.example.hrms.dto.EntitlementDto;
import com.example.hrms.dto.UserDto;
import com.example.hrms.model.Entitlement;
import com.example.hrms.model.User;
import com.example.hrms.service.EntitlementService;
import com.example.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private EntitlementService entitlementService;

    @PostMapping("/user")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        User user = convertToEntity(userDto);
        User newUser = userService.save(user);
        return ResponseEntity.ok(convertToDto(newUser));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> users = userService.findAll();
        List<UserDto> userDtos = users.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);
    }

    @PostMapping("/entitlement")
    public ResponseEntity<EntitlementDto> saveEntitlement(@RequestBody EntitlementDto entitlementDto) {
        Entitlement entitlement = convertToEntity(entitlementDto);
        Entitlement newEntitlement = entitlementService.saveEntitlement(entitlement);
        return ResponseEntity.ok(convertToDto(newEntitlement));
    }

    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setManagerId(user.getManagerId());
        return dto;
    }

    private User convertToEntity(UserDto dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setManagerId(dto.getManagerId());
        return user;
    }

    private EntitlementDto convertToDto(Entitlement entitlement) {
        EntitlementDto dto = new EntitlementDto();
        dto.setId(entitlement.getId());
        dto.setUserId(entitlement.getUserId());
        dto.setLeaveType(entitlement.getLeaveType());
        dto.setTotalAllocation(entitlement.getTotalAllocation());
        dto.setUsed(entitlement.getUsed());
        dto.setRemaining(entitlement.getRemaining());
        return dto;
    }

    private Entitlement convertToEntity(EntitlementDto dto) {
        Entitlement entitlement = new Entitlement();
        entitlement.setId(dto.getId());
        entitlement.setUserId(dto.getUserId());
        entitlement.setLeaveType(dto.getLeaveType());
        entitlement.setTotalAllocation(dto.getTotalAllocation());
        entitlement.setUsed(dto.getUsed());
        entitlement.setRemaining(dto.getRemaining());
        return entitlement;
    }
}
