package com.tausif.services;

import com.tausif.repository.ProjectManagerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectManService {

    @Autowired
    private ProjectManagerRepo pmRepo;
}
