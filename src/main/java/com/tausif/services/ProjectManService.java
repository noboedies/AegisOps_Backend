package com.tausif.services;

import com.tausif.configurations.RegisterReqDto;
import com.tausif.configurations.ResponseDto;
import com.tausif.dto.ProjectManagerReqDto;
import com.tausif.dto.ProjectManagerResDto;
import com.tausif.entities.ProjectManager;
import com.tausif.repository.ProjectManagerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProjectManService {


    @Autowired
    private RegisterReqDto reqDto;
    @Autowired
    private ResponseDto responseDto;

    @Autowired
    private ProjectManagerRepo pmRepo;

    private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public ProjectManagerResDto login(String username, String password) {
        ProjectManager pm = pmRepo.findByEmail(username);
        if(pm == null){
            pm = pmRepo.findByUsername(username);
        }
        if(pm != null && bcrypt.matches(password, pm.getPassword())){
            return responseDto.mapToProjectManagerResDto(pm);
        }
        return null;
    }
}
