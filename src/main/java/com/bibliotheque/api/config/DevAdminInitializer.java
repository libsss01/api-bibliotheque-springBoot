package com.bibliotheque.api.config;

import com.bibliotheque.api.model.Role;
import com.bibliotheque.api.model.User;
import com.bibliotheque.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@Profile("dev")
@RequiredArgsConstructor
public class DevAdminInitializer {

    private final UserRepository userRepository;

    @Value("${dev.Password}")
    private String dev_password;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Bean
    public CommandLineRunner initAdmin() {
        return args -> {

            if (userRepository.existsByIdentifiant("ADMIN_002")) {
                return;
            }


            User admin = new User();

            admin.setIdentifiant("ADMIN_002");
            admin.setUsername("admin");
            admin.setPassword(encoder.encode(dev_password));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("ADMIN de test créé !");
        };
    }
}