package com.example.hrms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "entitlements")
public class Entitlement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "leave_type")
    private String leaveType;

    @Column(name = "total_allocation")
    private Integer totalAllocation;

    private Integer used;
    private Integer remaining;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public Integer getTotalAllocation() {
        return totalAllocation;
    }

    public void setTotalAllocation(Integer totalAllocation) {
        this.totalAllocation = totalAllocation;
    }

    public Integer getUsed() {
        return used;
    }

    public void setUsed(Integer used) {
        this.used = used;
    }

    public Integer getRemaining() {
        return remaining;
    }

    public void setRemaining(Integer remaining) {
        this.remaining = remaining;
    }
}
