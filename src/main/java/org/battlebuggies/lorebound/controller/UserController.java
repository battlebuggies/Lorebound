package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.UserResponseDTO;
import org.battlebuggies.lorebound.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<UserResponseDTO> getUser() {
        UserResponseDTO user = userService.getUser();
        return ResponseEntity.ok(user);
    }

    @PutMapping("/update")
    public ResponseEntity<UserResponseDTO> updateUser(
            @RequestBody UserResponseDTO userResponseDTO) {

        UserResponseDTO updatedUser = userService.updateUser(userResponseDTO);
        return ResponseEntity.ok(updatedUser);
    }
}