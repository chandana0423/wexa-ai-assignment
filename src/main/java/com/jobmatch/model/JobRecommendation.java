package com.jobmatch.model;

import java.util.List;

public class JobRecommendation {

    private String jobId;
    private String title;
    private String location;
    private int matchedSkills;
    private int totalSkills;
    private double percentage;
    private List<String> missingSkills;

    public JobRecommendation() {
    }

    public JobRecommendation(
            String jobId,
            String title,
            String location,
            int matchedSkills,
            int totalSkills,
            double percentage,
            List<String> missingSkills) {

        this.jobId = jobId;
        this.title = title;
        this.location = location;
        this.matchedSkills = matchedSkills;
        this.totalSkills = totalSkills;
        this.percentage = percentage;
        this.missingSkills = missingSkills;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(int matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public int getTotalSkills() {
        return totalSkills;
    }

    public void setTotalSkills(int totalSkills) {
        this.totalSkills = totalSkills;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }
}