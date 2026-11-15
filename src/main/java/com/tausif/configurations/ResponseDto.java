package com.tausif.configurations;


import com.tausif.dto.ProjectManagerResDto;
import com.tausif.dto.TeamLeadResDto;
import com.tausif.dto.UserResDto;
import com.tausif.entities.ProjectManager;
import com.tausif.entities.TeamLead;
import com.tausif.entities.User;
import org.springframework.stereotype.Component;

@Component
public class ResponseDto {

    public UserResDto mapToUserResDto(User user){
        UserResDto userResDto = new UserResDto();
        userResDto.setEmail(user.getEmail());
        userResDto.setName(user.getName());
        userResDto.setStatus(user.getStatus());
        userResDto.setPhone(user.getPhone());
        userResDto.setUsername(user.getUsername());
        userResDto.setOrganization(user.getOrganization());
//        userResDto.setProfile(user.getProfile());
        return userResDto;
    }

    public ProjectManagerResDto mapToProjectManagerResDto(ProjectManager projectManager){
        ProjectManagerResDto projectManagerResDto = new ProjectManagerResDto();
        projectManagerResDto.setEmail(projectManager.getEmail());
        projectManagerResDto.setUserEmail(projectManager.getUserEmail());
        projectManagerResDto.setName(projectManager.getName());
        projectManagerResDto.setStatus(projectManager.getStatus());
        projectManagerResDto.setPhone(projectManager.getPhone());
        projectManagerResDto.setUsername(projectManager.getUsername());
        projectManagerResDto.setEmpId(projectManager.getEmpId());
        projectManagerResDto.setProfile(projectManager.getProfile());
        projectManagerResDto.setIdCard(projectManager.getIdCard());
        return projectManagerResDto;
    }

    public TeamLeadResDto mapTopTeamLead(TeamLead teamLead){
        TeamLeadResDto teamLeadResDto = new TeamLeadResDto();
        teamLeadResDto.setEmail(teamLead.getEmail());
        teamLeadResDto.setName(teamLead.getName());
        teamLeadResDto.setPhone(teamLead.getPhone());
        teamLeadResDto.setEmpId(teamLead.getEmpId());
        teamLeadResDto.setUserEmail(teamLead.getUserEmail());
        teamLeadResDto.setPmEmail(teamLead.getPmEmail());
        teamLeadResDto.setUsername(teamLead.getUsername());
        teamLeadResDto.setIdCard(teamLead.getIdCard());
        teamLeadResDto.setProfile(teamLead.getProfile());
        teamLeadResDto.setStatus(teamLead.getStatus());
        return teamLeadResDto;
    }
}
