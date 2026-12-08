package org.battlebuggies.lorebound.dto;

public record CreateSessionLogRequest(
        String title,
        String body
) {}