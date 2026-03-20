package com.job_tracker.repository;

import com.job_tracker.entity.Job;
import com.job_tracker.entity.User;
import com.job_tracker.enums.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    // find list of jobs belonging to one user
    List<Job> findByUser(User user);

    // Find jobs by user and status (useful for filtering)
    List<Job> findByUserAndStatus(User user, JobStatus status);

}
