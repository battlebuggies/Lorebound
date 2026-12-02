package org.battlebuggies.lorebound.service;

import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ArticleTemplateService {

    public String generateTemplate(String type) {

        return switch (type.toLowerCase(Locale.ROOT)) {
// I had ChatGPT generate this cuz I dont know how D&D works tbh
            case "monster" -> """
                    Description:

                    Appearance:

                    Habitat:

                    Abilities:

                    Strengths:

                    Weaknesses:

                    Behaviour:

                    Additional notes:
                    """;

            case "religion" -> """
                    Description:

                    Deity:

                    Beliefs:

                    History:

                    Rituals and traditions:

                    Holy symbols:

                    Followers:

                    Additional notes:
                    """;

            case "item" -> """
                    Description:

                    Appearance:

                    Rarity:

                    Properties:

                    Abilities:

                    History:

                    Additional notes:
                    """;

            case "organization" -> """
                    Description:

                    Purpose:

                    Leadership:

                    Members:

                    Headquarters:

                    History:

                    Allies and enemies:

                    Additional notes:
                    """;

            default -> "";
        };
    }
}