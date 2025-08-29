package com.example.jwtauthdemo.bootstrap;

import com.example.jwtauthdemo.entity.AppUser;
import com.example.jwtauthdemo.entity.Record;
import com.example.jwtauthdemo.repository.RecordRepository;
import com.example.jwtauthdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RecordRepository recordRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("password"));
            admin.setRoles("ROLE_READ,ROLE_WRITE");
            userRepository.save(admin);
        }
        if (userRepository.findByUsername("reader").isEmpty()) {
            AppUser reader = new AppUser();
            reader.setUsername("reader");
            reader.setPassword(passwordEncoder.encode("password"));
            reader.setRoles("ROLE_READ");
            userRepository.save(reader);
        }
        if (recordRepository.count() == 0) {
            Record r = new Record();
            r.setTitle("Hello");
            r.setContent("Sample record");
            recordRepository.save(r);
        }
    }
}
