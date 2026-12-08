package org.battlebuggies.lorebound.dto;

//Used to fetch user data
public record UserResponseDTO(
        String username,
        String password
) {}