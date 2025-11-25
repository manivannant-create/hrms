package com.example.hrms.service;

import com.example.hrms.model.WfhRequest;
import com.example.hrms.repository.WfhRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Service
public class WfhRequestService {

    @Autowired
    private WfhRequestRepository wfhRequestRepository;

    public WfhRequest applyWfh(WfhRequest wfhRequest) {
        // Validation: max 2 WFH per week
        LocalDate weekStart = wfhRequest.getFromDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate weekEnd = wfhRequest.getFromDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        List<WfhRequest> wfhRequestsInWeek = wfhRequestRepository.findByUserIdAndFromDateBetween(wfhRequest.getUserId(), weekStart, weekEnd);
        if (wfhRequestsInWeek.size() >= 2) {
            throw new RuntimeException("Maximum 2 WFH requests per week are allowed");
        }
        return wfhRequestRepository.save(wfhRequest);
    }

    public List<WfhRequest> getMyWfhRequests(Long userId) {
        return wfhRequestRepository.findByUserId(userId);
    }
}
