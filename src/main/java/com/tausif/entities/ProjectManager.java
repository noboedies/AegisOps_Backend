package com.tausif.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ProjectManager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String password;
    private String empId;
    private String status;
    @Column(nullable = true, columnDefinition = "longblob")
    private byte[] profile;
    @Column(nullable = true, columnDefinition = "longblob")
    private byte[] idCard;

    @ManyToOne
    private User user;

}
