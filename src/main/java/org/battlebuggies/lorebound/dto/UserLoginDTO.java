package org.battlebuggies.lorebound.dto;

//Used for login
public record UserLoginDTO(
        String username,
        String password
) {}