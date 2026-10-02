package com.tausif.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegDto {

    @Email
    @NotBlank
    private String email;
    private String username;
    private String name;
    private String phone;
    private String organization;
    private String status;
    private String password;
    @Column(nullable = true, columnDefinition = "longblob")
    private byte[] profile;

}
