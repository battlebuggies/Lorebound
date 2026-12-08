package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.dto.UserResponseDTO;
import org.battlebuggies.lorebound.model.User;
import org.battlebuggies.lorebound.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO getUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        assert authentication != null;
        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponseDTO(
                user.getUsername(),
                //
                null
        );
    }

    public UserResponseDTO updateUser(UserResponseDTO userResponseDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        assert authentication != null;
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(userResponseDTO.username());
        if (userResponseDTO.password() != null && !userResponseDTO.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(userResponseDTO.password()));
        }

        User updatedUser = userRepository.save(user);

        return new UserResponseDTO(
                updatedUser.getUsername(),
                updatedUser.getPassword()
        );
    }
}