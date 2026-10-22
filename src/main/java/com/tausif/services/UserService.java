package com.tausif.services;

import com.tausif.configurations.RegisterReqDto;
import com.tausif.configurations.ResponseDto;
import com.tausif.dto.*;
import com.tausif.entities.ProjectManager;
import com.tausif.entities.User;
import com.tausif.repository.ProjectManagerRepo;
import com.tausif.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RegisterReqDto reqDto;
    @Autowired
    private ResponseDto responseDto;
    @Autowired
    private ProjectManagerRepo pmrepo;

    private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public UserResDto register(UserRegDto userRegDto) {

        User u = userRepo.findByEmail(userRegDto.getEmail());
        if (u != null) {
            return null;
        }
        u = reqDto.mapToUserEntity(userRegDto);
        u.setPassword(bcrypt.encode(u.getPassword()));
        userRepo.save(u);
        return responseDto.mapToUserResDto(u);
    }

    public UserResDto checkLogin(String email, String password) {
        User u = userRepo.findByEmail(email);
        if(u == null){
            u = userRepo.findByUsername(email);
        }
        if(u != null && bcrypt.matches(password, u.getPassword())){
            return  responseDto.mapToUserResDto(u);
        }
        return null;
    }

    public ProjectManagerResDto registerPm(ProjectManagerReqDto projectManagerReqDto) {
        ProjectManager pm = pmrepo.findByEmail(projectManagerReqDto.getEmail());
        if(pm != null){
            return null;
        }else{
            pm = reqDto.mapToPmEntity(projectManagerReqDto);
            pm.setPassword(bcrypt.encode(projectManagerReqDto.getPassword()));
            pmrepo.save(pm);
            return responseDto.mapToProjectManagerResDto(pm);
        }
    }

    public List<ProjectManagerResDto> getAllManagers(String email) {

        List<ProjectManager> managers =
                pmrepo.findByUserEmail(email);

        return managers.stream()
                .map(responseDto::mapToProjectManagerResDto)
                .toList();
    }
}
