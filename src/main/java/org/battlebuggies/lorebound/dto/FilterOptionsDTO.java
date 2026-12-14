package org.battlebuggies.lorebound.dto;

import java.util.List;

public record FilterOptionsDTO(
        List<Option> types,
        List<Option> tags
) {
    public record Option(int id, String title){}
}
