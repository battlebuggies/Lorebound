package org.battlebuggies.lorebound.model.dto;

import java.util.List;
import java.util.Set;

//Also different from create because this time no need for type and campaign
public record ArticleEdit(
        String title,
        String body,
        String imgPath,
        boolean isPublished,
        Set<String> tags,
        List<FieldValueRequest> fields
) {
}