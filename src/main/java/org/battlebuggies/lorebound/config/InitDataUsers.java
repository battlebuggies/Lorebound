package org.battlebuggies.lorebound.config;

import org.battlebuggies.lorebound.model.User;
import org.battlebuggies.lorebound.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitDataUsers {

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.findByUsername("test").isEmpty()) {
                User admin = new User(
                        "test",
                        passwordEncoder.encode("123")
                );

                userRepository.save(admin);
            }
        };
    }
}