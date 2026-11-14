package com.tausif.services;

import com.tausif.configurations.RegisterReqDto;
import com.tausif.configurations.ResponseDto;
import com.tausif.dto.ProjectManagerReqDto;
import com.tausif.dto.ProjectManagerResDto;
import com.tausif.dto.TeamLeadReqDto;
import com.tausif.dto.TeamLeadResDto;
import com.tausif.entities.ProjectManager;
import com.tausif.entities.TeamLead;
import com.tausif.repository.ProjectManagerRepo;
import com.tausif.repository.TeamLeadRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectManService {


    @Autowired
    private RegisterReqDto reqDto;
    @Autowired
    private ResponseDto responseDto;

    @Autowired
    private ProjectManagerRepo pmRepo;

    @Autowired
    private TeamLeadRepo teamLeadRepo;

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

    public TeamLeadResDto registerTl(TeamLeadReqDto teamLeadReqDto) {
        TeamLead tl = teamLeadRepo.findByEmail(teamLeadReqDto.getEmail());
        if(tl != null){
            return null;
        }
        tl = reqDto.mapToTlEntity(teamLeadReqDto);
        tl.setPassword(bcrypt.encode(teamLeadReqDto.getPassword()));
        teamLeadRepo.save(tl);
        return responseDto.mapTopTeamLead(tl);
    }

    public List<TeamLeadResDto> findAllByPmEmail(String email) {
        List<TeamLead> teamLeads = teamLeadRepo.findAllByPmEmail(email);
        return teamLeads.stream()
                .map(responseDto::mapTopTeamLead)
                .toList();
    }

    public ProjectManagerResDto findByEmail(String email) {
        ProjectManager pm = pmRepo.findByEmail(email);
        return responseDto.mapToProjectManagerResDto(pm);
    }
}
