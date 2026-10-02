package com.tausif.controller;

import com.tausif.dto.UserRegDto;
import com.tausif.dto.UserResDto;
import com.tausif.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResDto> register(@RequestPart UserRegDto userRegDto, @RequestPart(required = false) MultipartFile profile) throws IOException {
        if(profile != null && !profile.isEmpty()){
            userRegDto.setProfile(profile.getBytes());
        }else{
            userRegDto.setProfile(null);
        }
        UserResDto user = userService.register(userRegDto, profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
