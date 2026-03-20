package com.job_tracker.controller;

import com.job_tracker.dto.job.JobRequestDTO;
import com.job_tracker.dto.job.JobResponseDTO;
import com.job_tracker.entity.User;
import com.job_tracker.services.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/jobs")
@RequiredArgsConstructor

public class JobController {
        private final JobService jobService;

        // CREATE A NEW job
        @PostMapping
        public ResponseEntity<JobResponseDTO> createJob(@AuthenticationPrincipal User currentUser, @Valid @RequestBody JobRequestDTO request){
            return new ResponseEntity<>(jobService.createJob(request, currentUser), HttpStatus.CREATED);
        }
        // GET ALL jobs
        @GetMapping
        public ResponseEntity<List<JobResponseDTO>> getAllJobsByUser(@AuthenticationPrincipal User currentUser){
            return ResponseEntity.ok(jobService.getAllJobsByUser(currentUser));
        }

        // GET one job by ID
        @GetMapping("/{id}")
        public ResponseEntity<JobResponseDTO> getJobById(@PathVariable Long id, @AuthenticationPrincipal User currentUser){
            return ResponseEntity.ok(jobService.getJobById(id, currentUser));
        }

        @PutMapping("/{id}")
        public ResponseEntity<JobResponseDTO> updateJob(
                @PathVariable Long id,
                @AuthenticationPrincipal User currentUser,
                @Valid @RequestBody JobRequestDTO request){
            return ResponseEntity.ok(jobService.updateJob(id, currentUser, request));
        }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteJob(@PathVariable Long id, @AuthenticationPrincipal User currentUser){
            jobService.deleteJob(id, currentUser);
            return ResponseEntity.noContent().build();
        }


}


