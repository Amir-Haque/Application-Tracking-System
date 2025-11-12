package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.model.ApplicationStatus;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.service.JobApplicationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repo;

    public JobApplicationServiceImpl(JobApplicationRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<JobApplicationResponse> listAll(ApplicationStatus status, String q) {
        List<JobApplication> list;
        if (q != null && !q.isBlank()) {
            list = repo.findByCompanyContainingIgnoreCaseOrPositionContainingIgnoreCase(q, q);
        } else if (status != null) {
            list = repo.findByStatus(status);
        } else {
            list = repo.findAll();
        }
        return list.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public JobApplicationResponse getById(Long id) {
        return repo.findById(id).map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public JobApplicationResponse create(JobApplicationRequest request) {
        JobApplication app = new JobApplication();
        copyRequestToEntity(request, app);
        JobApplication saved = repo.save(app);
        return toResponse(saved);
    }

    @Override
    public JobApplicationResponse update(Long id, JobApplicationRequest request) {
        JobApplication app = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        copyRequestToEntity(request, app);
        JobApplication saved = repo.save(app);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public JobApplicationResponse changeStatus(Long id, ApplicationStatus status) {
        JobApplication app = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        app.setStatus(status);
        return toResponse(repo.save(app));
    }

    private void copyRequestToEntity(JobApplicationRequest req, JobApplication e) {
        e.setCompany(req.getCompany());
        e.setPosition(req.getPosition());
        e.setAppliedDate(req.getAppliedDate());
        if (req.getStatus() != null) e.setStatus(req.getStatus());
        e.setNotes(req.getNotes());
        e.setSource(req.getSource());
        e.setApplicationUrl(req.getApplicationUrl());
    }

    private JobApplicationResponse toResponse(JobApplication e) {
        JobApplicationResponse r = new JobApplicationResponse();
        r.setId(e.getId());
        r.setCompany(e.getCompany());
        r.setPosition(e.getPosition());
        r.setAppliedDate(e.getAppliedDate());
        r.setStatus(e.getStatus());
        r.setNotes(e.getNotes());
        r.setSource(e.getSource());
        r.setApplicationUrl(e.getApplicationUrl());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        return r;
    }
}
