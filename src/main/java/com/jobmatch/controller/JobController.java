package com.jobmatch.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.jobmatch.model.Candidate;
import com.jobmatch.model.JobRecommendation;
import com.jobmatch.service.JobService;

@RestController
@RequestMapping("/api")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @GetMapping("/candidates/{id}")
    public Candidate candidate(
            @PathVariable String id) {

        return service.getCandidate(id);
    }

    @GetMapping("/candidates/{id}/skills")
    public List<String> skills(
            @PathVariable String id) {

        return service.getSkills(id);
    }

    @GetMapping("/candidates/{id}/recommendations")
    public List<JobRecommendation> recommendations(
            @PathVariable String id) {

        return service.getRecommendations(id);
    }
}