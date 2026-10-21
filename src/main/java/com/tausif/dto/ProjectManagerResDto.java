package com.tausif.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectManagerResDto {

    private String name;
    private String username;
    private String email;
    private String userEmail;
    private String phone;
    private String empId;
    private String status;
//    private byte[] profile;
//    private byte[] idCard;

}
