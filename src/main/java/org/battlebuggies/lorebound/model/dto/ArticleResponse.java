package org.battlebuggies.lorebound.model.dto;

import org.battlebuggies.lorebound.model.FieldValue;

import java.util.List;
import java.util.Set;

// Different from ArticleCreate because articlecreate is what goes INTO the backend
// While ArticleResponse if for what is going OUT of the backend
public record ArticleResponse(
        int id,
        int campaignId,
        String type,
        String title,
        String body,
        String imgPath,
        boolean isPublished,
        Set<String> tags,
        List<FieldValueResponse> fields
) {
}
