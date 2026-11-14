package com.tausif.controller;

import com.tausif.dto.ProjectManagerReqDto;
import com.tausif.dto.ProjectManagerResDto;
import com.tausif.dto.TeamLeadReqDto;
import com.tausif.dto.TeamLeadResDto;
import com.tausif.entities.ProjectManager;
import com.tausif.services.ProjectManService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pm")
public class ProjectManagerController {

    @Autowired
    private ProjectManService pmService;

    @PostMapping("/login")
    public ResponseEntity<ProjectManagerResDto> login(@RequestParam String username, @RequestParam String password){
        ProjectManagerResDto pmResDto = pmService.login(username, password);
        return ResponseEntity.ok().body(pmResDto);
    }

    @PostMapping("/registerTl")
    public ResponseEntity<TeamLeadResDto> registerTl(@RequestBody TeamLeadReqDto teamLeadReqDto){
        TeamLeadResDto teamLeadResDto = pmService.registerTl(teamLeadReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(teamLeadResDto);
    }

    @GetMapping("/findAllByPmEmail/{email}")
    public ResponseEntity<?> findAllByPmEmail(@PathVariable String email){
        List<TeamLeadResDto> teamLeadResDtos = pmService.findAllByPmEmail(email);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(teamLeadResDtos);
    }

    @GetMapping("/findByEmail/{email}")
    public ResponseEntity<ProjectManagerResDto> findByEmail(@PathVariable String email){
        ProjectManagerResDto pmRes = pmService.findByEmail(email);
        return ResponseEntity.ok().body(pmRes);
    }
}
