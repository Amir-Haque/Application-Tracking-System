package com.example.jobtracker.dto;

import com.example.jobtracker.model.ApplicationStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Data
public class JobApplicationResponse {
    private Long id;
    private String company;
    private String position;
    private LocalDate appliedDate;
    private ApplicationStatus status;
    private String notes;
    private String source;
    private String applicationUrl;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
