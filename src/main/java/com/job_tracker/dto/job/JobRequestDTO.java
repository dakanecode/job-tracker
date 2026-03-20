package com.job_tracker.dto.job;

import com.job_tracker.enums.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobRequestDTO {
    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "job title is required")
    private String jobTitle;

    private String jobUrl;
    private String notes;

    @NotNull(message = "job status")
    private JobStatus status;

    @NotNull(message = "applied date")
    private LocalDate appliedDate;
}

