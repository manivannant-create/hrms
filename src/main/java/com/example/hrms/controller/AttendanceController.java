package com.example.hrms.controller;

import com.example.hrms.dto.AttendanceDto;
import com.example.hrms.model.Attendance;
import com.example.hrms.model.User;
import com.example.hrms.service.AttendanceService;
import com.example.hrms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<AttendanceDto> saveAttendance(@RequestBody AttendanceDto attendanceDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        Attendance attendance = convertToEntity(attendanceDto);
        attendance.setUserId(user.getId());

        Attendance newAttendance = attendanceService.saveAttendance(attendance);
        return ResponseEntity.ok(convertToDto(newAttendance));
    }

    @GetMapping("/my")
    public ResponseEntity<List<AttendanceDto>> getMyAttendance(@RequestParam String month) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        User user = (User) userService.loadUserByUsername(currentPrincipalName);

        LocalDate startDate = LocalDate.parse(month + "-01");
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        List<Attendance> attendanceList = attendanceService.getMyAttendance(user.getId(), startDate, endDate);
        List<AttendanceDto> attendanceDtos = attendanceList.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(attendanceDtos);
    }

    private AttendanceDto convertToDto(Attendance attendance) {
        AttendanceDto dto = new AttendanceDto();
        dto.setId(attendance.getId());
        dto.setUserId(attendance.getUserId());
        dto.setDate(attendance.getDate());
        dto.setType(attendance.getType());
        return dto;
    }

    private Attendance convertToEntity(AttendanceDto dto) {
        Attendance attendance = new Attendance();
        attendance.setId(dto.getId());
        attendance.setUserId(dto.getUserId());
        attendance.setDate(dto.getDate());
        attendance.setType(dto.getType());
        return attendance;
    }
}
