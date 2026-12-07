package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.UserResponseDTO;
import org.battlebuggies.lorebound.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserRestController {

    private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }

    // GET and POST
    @GetMapping
    public ResponseEntity<UserResponseDTO> getUser() {
        return ResponseEntity.ok(userService.getUser());
    }

    @PutMapping
    public ResponseEntity<UserResponseDTO> editUser(
            @RequestBody UserResponseDTO userResponseDTO) {

        return ResponseEntity.ok(userService.editUser(userResponseDTO));
    }
}