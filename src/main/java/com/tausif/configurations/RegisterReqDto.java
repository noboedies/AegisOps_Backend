package com.tausif.configurations;

import com.tausif.dto.DevelopersReqDto;
import com.tausif.dto.ProjectManagerReqDto;
import com.tausif.dto.TeamLeadReqDto;
import com.tausif.dto.UserRegDto;
import com.tausif.entities.Developers;
import com.tausif.entities.ProjectManager;
import com.tausif.entities.TeamLead;
import com.tausif.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RegisterReqDto {


    public User mapToUserEntity(UserRegDto userRegDto){
        User user = new User();
        user.setEmail(userRegDto.getEmail());
        user.setName(userRegDto.getName());
        user.setPhone(userRegDto.getPhone());
        user.setPassword(userRegDto.getPassword());
        user.setOrganization(userRegDto.getOrganization());
        user.setStatus("Active");
        user.setUsername(userRegDto.getUsername());
//        user.setProfile(userRegDto.getProfile());
        return user;
    }

    public Developers mapToDevEntity(DevelopersReqDto developersReqDto){
        Developers developers = new Developers();
        developers.setEmail(developersReqDto.getEmail());
        developers.setName(developersReqDto.getName());
        developers.setPassword(developersReqDto.getPassword());
        developers.setPhone(developersReqDto.getPhone());
        developers.setStatus("Active");
        developers.setUsername(developersReqDto.getUsername());
        developers.setProfile(developersReqDto.getProfile());
        developers.setEmpId(developersReqDto.getEmpId());
        developers.setIdCard(developersReqDto.getIdCard());
        return developers;
    }

    public ProjectManager mapToPmEntity(ProjectManagerReqDto pmReqDto){
        ProjectManager pm = new ProjectManager();
        pm.setEmail(pmReqDto.getEmail());
        pm.setUserEmail(pmReqDto.getUserEmail());
        pm.setName(pmReqDto.getName());
        pm.setPassword(pmReqDto.getPassword());
        pm.setPhone(pmReqDto.getPhone());
        pm.setEmpId(pmReqDto.getEmpId());
        pm.setUsername(pmReqDto.getUsername());
        pm.setStatus("Active");
        pm.setProfile(pmReqDto.getProfile());
//        pm.setIdCard(pmReqDto.getIdCard());
//        pm.setIdCard(pmReqDto.getIdCard());
        return pm;
    }

    public TeamLead mapToTlEntity(TeamLeadReqDto tlReqDto){
        TeamLead tl = new TeamLead();
        tl.setEmail(tlReqDto.getEmail());
        tl.setPmEmail(tlReqDto.getPmEmail());
        tl.setUserEmail(tlReqDto.getUserEmail());
        tl.setName(tlReqDto.getName());
        tl.setPassword(tlReqDto.getPassword());
        tl.setPhone(tlReqDto.getPhone());
//        tl.setProfile(tlReqDto.getProfile());
        tl.setEmpId(tlReqDto.getEmpId());
        tl.setUsername(tlReqDto.getUsername());
        tl.setStatus("Active");
//        tl.setIdCard(tlReqDto.getIdCard());
        return tl;
    }

}
