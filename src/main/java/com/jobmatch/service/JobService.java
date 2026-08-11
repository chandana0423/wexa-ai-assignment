package com.jobmatch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobmatch.model.Candidate;
import com.jobmatch.model.JobRecommendation;
import com.jobmatch.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public Candidate getCandidate(String id) {
        return repository.findCandidate(id);
    }

    public List<String> getSkills(String id) {
        return repository.findSkills(id);
    }

    public List<JobRecommendation> getRecommendations(
            String id) {

        return repository.findRecommendations(id);
    }
}