package com.tausif.services;

import com.tausif.repository.TeamLeadRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeamLeadService {

    @Autowired
    private TeamLeadRepo tlRepo;
}
