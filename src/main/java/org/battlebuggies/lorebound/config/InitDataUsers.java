package org.battlebuggies.lorebound.config;

import org.battlebuggies.lorebound.model.User;
import org.battlebuggies.lorebound.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitDataUsers {

    @Value("${admin.username}")
    private String username;

    @Value("${admin.password}")
    private String password;

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.findByUsername(username).isEmpty()) {
                User admin = new User(
                        username,
                        passwordEncoder.encode(password)
                );

                userRepository.save(admin);
            }
        };
    }
}