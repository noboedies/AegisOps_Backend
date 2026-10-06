package com.tausif.services;

import com.tausif.configurations.RegisterReqDto;
import com.tausif.configurations.ResponseDto;
import com.tausif.dto.UserRegDto;
import com.tausif.dto.UserResDto;
import com.tausif.entities.User;
import com.tausif.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RegisterReqDto reqDto;
    @Autowired
    private ResponseDto responseDto;

    public UserResDto register(UserRegDto userRegDto) {

        User u = userRepo.findByEmail(userRegDto.getEmail());
        if (u != null) {
            return null;
        }
        u = reqDto.mapToUserEntity(userRegDto);
        userRepo.save(u);
        return responseDto.mapToUserResDto(u);
    }

    public UserResDto checkLogin(String email, String password) {
        User u = userRepo.findByEmail(email);
        if(u == null){
            u = userRepo.findByUsername(email);
        }
        if(u != null && u.getPassword().equals(password)){
            return  responseDto.mapToUserResDto(u);
        }
        return null;
    }
}
