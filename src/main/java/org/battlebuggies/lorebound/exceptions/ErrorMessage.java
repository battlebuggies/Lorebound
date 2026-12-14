package org.battlebuggies.lorebound.exceptions;

import java.time.LocalDate;

public record ErrorMessage(int statusCode, LocalDate date, String message, String description) {
}
