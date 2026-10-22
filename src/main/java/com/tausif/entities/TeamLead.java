package com.tausif.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TeamLead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String pmEmail;
    private String userEmail;
    private String username;
    private String phone;
    private String status;
    private String empId;
    private String password;
//    @Column(columnDefinition = "longblob", nullable = true)
//    private byte[] profile;
//    @Column(columnDefinition = "longblob", nullable = true)
//    private byte[] idCard;

}
