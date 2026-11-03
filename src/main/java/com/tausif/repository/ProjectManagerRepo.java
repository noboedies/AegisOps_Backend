package com.tausif.repository;

import com.tausif.entities.ProjectManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectManagerRepo extends JpaRepository<ProjectManager, Long> {
    ProjectManager findByEmail(String email);

    List<ProjectManager> findByUserEmail(String email);

    ProjectManager findByUsername(String username);
}
