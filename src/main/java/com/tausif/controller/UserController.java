package com.tausif.controller;

import com.tausif.dto.UserLoginDto;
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
    public ResponseEntity<UserResDto> register(@RequestBody UserRegDto userRegDto) throws IOException {
        UserResDto userResDto = userService.register(userRegDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResDto);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResDto> login(@RequestBody UserLoginDto userLoginDto){
        UserResDto user = userService.checkLogin(userLoginDto);
        return ResponseEntity.ok().body(user);
    }
}
