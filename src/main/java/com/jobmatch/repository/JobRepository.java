package com.jobmatch.repository;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Repository;

import com.jobmatch.model.Candidate;
import com.jobmatch.model.JobRecommendation;

@Repository
public class JobRepository {

    private final Driver driver;

    public JobRepository(Driver driver) {
        this.driver = driver;
    }

    public Candidate findCandidate(String id) {

        String query =
                "MATCH (c:Candidate {id: $id}) " +
                "RETURN c.id AS id, " +
                "c.name AS name, " +
                "c.email AS email, " +
                "c.experience AS experience";

        try (Session session = driver.session()) {

            Result result = session.run(
                    query,
                    java.util.Map.of("id", id)
            );

            if (!result.hasNext()) {
                return null;
            }

            var record = result.single();

            return new Candidate(
                    record.get("id").asString(),
                    record.get("name").asString(),
                    record.get("email").asString(),
                    record.get("experience").asInt()
            );
        }
    }

    public List<String> findSkills(String id) {

        String query =
                "MATCH (c:Candidate {id: $id})" +
                "-[:HAS_SKILL]->(s:Skill) " +
                "RETURN s.name AS skill " +
                "ORDER BY s.name";

        List<String> skills = new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run(
                    query,
                    java.util.Map.of("id", id)
            );

            while (result.hasNext()) {
                skills.add(
                    result.next()
                         .get("skill")
                         .asString()
                );
            }
        }

        return skills;
    }

    public List<JobRecommendation> findRecommendations(
            String candidateId) {

        String query =
                "MATCH (c:Candidate {id: $candidateId}) " +
                "MATCH (j:Job)-[:REQUIRES_SKILL]->(required:Skill) " +
                "OPTIONAL MATCH (c)-[:HAS_SKILL]->(owned:Skill) " +
                "WITH j, " +
                "collect(DISTINCT required.name) AS requiredSkills, " +
                "collect(DISTINCT owned.name) AS candidateSkills " +

                "WITH j, requiredSkills, candidateSkills, " +
                "[x IN requiredSkills " +
                "WHERE NOT x IN candidateSkills] AS missing " +

                "WITH j, requiredSkills, missing, " +
                "size(requiredSkills) - size(missing) AS matched " +

                "RETURN j.id AS jobId, " +
                "j.title AS title, " +
                "j.location AS location, " +
                "matched, " +
                "size(requiredSkills) AS total, " +
                "missing";

        List<JobRecommendation> list =
                new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run(
                    query,
                    java.util.Map.of(
                            "candidateId",
                            candidateId
                    )
            );

            while (result.hasNext()) {

                var record = result.next();

                int matched =
                        record.get("matched").asInt();

                int total =
                        record.get("total").asInt();

                double percentage =
                        total == 0
                        ? 0
                        : (matched * 100.0) / total;

                List<String> missing =
                        record.get("missing")
                              .asList(v -> v.asString());

                list.add(
                        new JobRecommendation(
                                record.get("jobId").asString(),
                                record.get("title").asString(),
                                record.get("location").asString(),
                                matched,
                                total,
                                percentage,
                                missing
                        )
                );
            }
        }

        return list;
    }
}