package com.tausif.configurations;


import com.tausif.dto.UserResDto;
import com.tausif.entities.User;
import org.springframework.stereotype.Component;

@Component
public class ResponseDto {

    public UserResDto mapToUserResDto(User user){
        UserResDto userResDto = new UserResDto();
        userResDto.setEmail(userResDto.getEmail());
        userResDto.setName(user.getName());
        userResDto.setStatus(user.getStatus());
        userResDto.setPhone(user.getPhone());
        userResDto.setUsername(user.getUsername());
        userResDto.setOrganization(user.getOrganization());
        userResDto.setProfile(user.getProfile());
        return userResDto;
    }
}
