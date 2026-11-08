package com.tausif;

import com.tausif.entities.Admin;
import com.tausif.repository.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class DataInitializer implements CommandLineRunner {

    @Value("${admin.name}")
    private String name;
    @Value("${admin.email}")
    private String email;
    @Value("${admin.phone}")
    private String phone;
    @Value("${admin.password}")
    private String password;

    private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    @Autowired
    private AdminRepo adminRepo;


    @Override
    public void run(String... args) throws Exception {
        if(adminRepo.findById(email).orElse(null) == null){
            Admin a = new Admin();
            a.setName(name);
            a.setEmail(email);
            a.setPhone(phone);
            a.setPassword(bcrypt.encode(password));
            adminRepo.save(a);
        }
    }
}
