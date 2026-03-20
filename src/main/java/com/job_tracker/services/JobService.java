package com.job_tracker.services;

import com.job_tracker.dto.job.JobRequestDTO;
import com.job_tracker.dto.job.JobResponseDTO;
import com.job_tracker.entity.Job;
import com.job_tracker.entity.User;
import com.job_tracker.exception.ResourceNotFoundException;
import com.job_tracker.repository.JobRepository;
import com.job_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobService {
    public final JobRepository jobRepository;
    private final UserRepository userRepository;


    // create a job
    public JobResponseDTO createJob(JobRequestDTO request, User currentUser){

        Job job = Job.builder()
                .companyName(request.getCompanyName())
                .jobTitle(request.getJobTitle())
                .jobUrl(request.getJobUrl())
                .status(request.getStatus())
                .appliedDate(request.getAppliedDate())
                .notes(request.getNotes())
                .user(currentUser)
                .build();
        Job saved = jobRepository.save(job);

        return mapToResponseDTO(saved);
    }

    // get all jobs by users...number of jobs one applied for
    public List<JobResponseDTO> getAllJobsByUser(User currentUser){
        return jobRepository.findByUser(currentUser)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
//    getJobById
    public JobResponseDTO getJobById(Long id, User currentUser){
        Job job =  jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("job not found"));

        if (!job.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Job not found with id: " + id);
        }
        return mapToResponseDTO(job);
    }

    // update the job
    public JobResponseDTO updateJob(Long id, User currentUser,JobRequestDTO request){
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("job not found"));
        if(!job.getUser().getId().equals(currentUser.getId())){
            throw new ResourceNotFoundException("job not found");
        }
        job.setCompanyName(request.getCompanyName());
        job.setJobTitle(request.getJobTitle());
        job.setJobUrl(request.getJobUrl());
        job.setStatus(request.getStatus());
        job.setAppliedDate(request.getAppliedDate());
        job.setNotes(request.getNotes());


        Job saved = jobRepository.save(job);
        return mapToResponseDTO(saved);

    }

    // delete job

    public void deleteJob(Long id, User currentUser){
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        if(!job.getUser().getId().equals(currentUser.getId())){
            throw new ResourceNotFoundException("Job not found");
        }
        jobRepository.deleteById(id);
    }
    // helper function
    private JobResponseDTO mapToResponseDTO(Job job){
        return JobResponseDTO.builder()
                .id(job.getId())
                .companyName(job.getCompanyName())
                .jobTitle(job.getJobTitle())
                .jobUrl(job.getJobUrl())
                .status(job.getStatus())
                .appliedDate(job.getAppliedDate())
                .notes(job.getNotes())
                .createdAt(job.getCreatedAt())
                .updatedAt(job.getUpdatedAt())
                .build();
    }
}
