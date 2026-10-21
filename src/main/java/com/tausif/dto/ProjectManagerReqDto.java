package com.tausif.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectManagerReqDto {

    private String name;
    private String username;
    private String email;
    private String userEmail;
    private String phone;
    private String password;
    private String empId;
    private String status;
//    private byte[] profile;
//    private byte[] idCard;

}
