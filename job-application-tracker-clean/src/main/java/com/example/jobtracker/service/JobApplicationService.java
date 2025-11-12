package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.model.ApplicationStatus;
import java.util.List;

public interface JobApplicationService {
    List<JobApplicationResponse> listAll(ApplicationStatus status, String q);
    JobApplicationResponse getById(Long id);
    JobApplicationResponse create(JobApplicationRequest request);
    JobApplicationResponse update(Long id, JobApplicationRequest request);
    void delete(Long id);
    JobApplicationResponse changeStatus(Long id, ApplicationStatus status);
}
