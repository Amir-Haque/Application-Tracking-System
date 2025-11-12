package com.example.jobtracker.dto;

import com.example.jobtracker.model.ApplicationStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class JobApplicationRequest {
    @NotBlank
    private String company;
    @NotBlank
    private String position;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appliedDate;

    private ApplicationStatus status;
    private String notes;
    private String source;
    private String applicationUrl;
}
