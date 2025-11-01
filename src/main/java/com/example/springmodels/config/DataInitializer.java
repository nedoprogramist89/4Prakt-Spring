package com.example.springmodels.config;

import com.example.springmodels.models.ModelUser;
import com.example.springmodels.models.RoleEnum;
import com.example.springmodels.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByUsername("admin")) {
            ModelUser admin = new ModelUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("Admin123!"));
            admin.setActive(true);
            
            Set<RoleEnum> adminRoles = new HashSet<>();
            adminRoles.add(RoleEnum.ADMIN);
            admin.setRoles(adminRoles);
            
            userRepository.save(admin);
        }

        if (!userRepository.existsByUsername("moderator")) {
            ModelUser moderator = new ModelUser();
            moderator.setUsername("moderator");
            moderator.setPassword(passwordEncoder.encode("Moder123!"));
            moderator.setActive(true);
            
            Set<RoleEnum> moderatorRoles = new HashSet<>();
            moderatorRoles.add(RoleEnum.MODERATOR);
            moderator.setRoles(moderatorRoles);
            
            userRepository.save(moderator);
        }

        if (!userRepository.existsByUsername("user")) {
            ModelUser user = new ModelUser();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("User123!"));
            user.setActive(true);
            
            Set<RoleEnum> userRoles = new HashSet<>();
            userRoles.add(RoleEnum.USER);
            user.setRoles(userRoles);
            
            userRepository.save(user);
        }
    }
}
