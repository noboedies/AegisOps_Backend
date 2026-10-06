package com.tausif.dto;

import com.tausif.entities.TeamLead;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DevelopersReqDto {

    private String name;
    private String username;
    private String email;
    private String phone;
    private String empId;
    private String status;
    private String password;
    private byte[] profile;
    private byte[] idCard;


}

