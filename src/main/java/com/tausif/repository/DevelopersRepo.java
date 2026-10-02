package com.tausif.repository;

import com.tausif.entities.Developers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevelopersRepo extends JpaRepository<Developers, Long> {
}
