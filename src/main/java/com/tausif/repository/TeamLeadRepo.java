package com.tausif.repository;

import com.tausif.entities.TeamLead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamLeadRepo extends JpaRepository<TeamLead, Long> {
    TeamLead findByEmail(String email);
}
