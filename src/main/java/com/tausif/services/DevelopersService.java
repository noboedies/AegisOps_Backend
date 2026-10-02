package com.tausif.services;

import com.tausif.repository.DevelopersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DevelopersService {

    @Autowired
    private DevelopersRepo developersRepo;
}
