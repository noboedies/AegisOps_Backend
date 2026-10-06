package com.tausif.services;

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

    public UserResDto register(UserRegDto userRegDto, MultipartFile profile) {
        return UserResDto;

    }




}
