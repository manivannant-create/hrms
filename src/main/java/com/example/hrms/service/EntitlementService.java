package com.example.hrms.service;

import com.example.hrms.model.Entitlement;
import com.example.hrms.repository.EntitlementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EntitlementService {

    @Autowired
    private EntitlementRepository entitlementRepository;

    public Entitlement saveEntitlement(Entitlement entitlement) {
        return entitlementRepository.save(entitlement);
    }
}
