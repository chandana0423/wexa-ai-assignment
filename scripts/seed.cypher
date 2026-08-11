CREATE (c:Candidate {
    id: 'C101',
    name: 'chandana',
    email: 'chandana@gmail.com',
    experience: 2
})

CREATE (s1:Skill {name: 'Java'})
CREATE (s2:Skill {name: 'SQL'})
CREATE (s3:Skill {name: 'Spring Boot'})
CREATE (s4:Skill {name: 'Docker'})
CREATE (s5:Skill {name: 'AWS'})

CREATE (j1:Job {
    id: 'J101',
    title: 'Java Developer',
    location: 'Bangalore'
})

CREATE (j2:Job {
    id: 'J102',
    title: 'Backend Developer',
    location: 'Hyderabad'
})

CREATE (j3:Job {
    id: 'J103',
    title: 'Cloud Developer',
    location: 'Pune'
})

CREATE (c)-[:HAS_SKILL]->(s1)
CREATE (c)-[:HAS_SKILL]->(s2)
CREATE (c)-[:HAS_SKILL]->(s3)

CREATE (j1)-[:REQUIRES_SKILL]->(s1)
CREATE (j1)-[:REQUIRES_SKILL]->(s2)
CREATE (j1)-[:REQUIRES_SKILL]->(s3)

CREATE (j2)-[:REQUIRES_SKILL]->(s1)
CREATE (j2)-[:REQUIRES_SKILL]->(s2)

CREATE (j3)-[:REQUIRES_SKILL]->(s1)
CREATE (j3)-[:REQUIRES_SKILL]->(s3)
CREATE (j3)-[:REQUIRES_SKILL]->(s4)
CREATE (j3)-[:REQUIRES_SKILL]->(s5)