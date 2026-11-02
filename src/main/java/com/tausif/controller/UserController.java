package com.tausif.controller;

import com.tausif.dto.*;
import com.tausif.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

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
    public ResponseEntity<UserResDto> login(@RequestParam String username, @RequestParam String password){
        UserResDto user = userService.checkLogin(username, password);
        return ResponseEntity.ok().body(user);
    }

    @PostMapping("/addPm")
    public ResponseEntity<ProjectManagerResDto> addPm(@RequestBody ProjectManagerReqDto projectManagerReqDto){
        ProjectManagerResDto pmResDto = userService.registerPm(projectManagerReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(pmResDto);
    }
    @GetMapping("/getAllManagers/{email}")
    public ResponseEntity<?> getAllManagers(@PathVariable String email){
        List<ProjectManagerResDto> managers = userService.getAllManagers(email);
        return ResponseEntity.ok().body(managers);
    }
}
