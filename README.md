# JobMatch

## Graph-Based Job Recommendation System

JobMatch is a Spring Boot application that recommends jobs based on a candidate's skills.

The application uses a graph database to connect candidates, skills, and jobs. It calculates a match percentage and displays missing skills for each job.

## Features

- Candidate search
- Candidate profile
- Candidate skills
- Job recommendations
- Skill matching
- Match percentage
- Missing skill identification
- Responsive web interface

## Technologies

- Java 21
- Spring Boot
- Spring Web MVC
- Thymeleaf
- Bootstrap 5
- JavaScript
- CognoDB
- Neo4j Java Driver
- Maven

## Application Flow

```text
Candidate ID
     |
     v
Candidate Information
     |
     v
Candidate Skills
     |
     v
Compare With Job Requirements
     |
     v
Match Percentage
     |
     v
Recommended Jobs
     |
     v
Missing Skills