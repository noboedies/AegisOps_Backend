package com.tausif.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Developers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String empId;
    private String status;
    private String password;
    @Column(columnDefinition = "longblob", nullable = true)
    private byte[] profile;
    @Column(columnDefinition = "longblob", nullable = true)
    private byte[] idCard;

    @ManyToOne
    private TeamLead teamLead;

}

