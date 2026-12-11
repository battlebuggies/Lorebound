package org.battlebuggies.lorebound.dto;

import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.Tag;

import java.util.List;

public record ArticleCardDTO(
        int id,
        String title,
        List<String> tags,
        String articleType,
        String imgPath
) {

    public static ArticleCardDTO translate(Article article) {

        // Only the tag titles go to the frontend, never the Tag entities themselves
        List<String> tagTitles = article.getTags() == null
                ? List.of()
                : article.getTags().stream()
                .map(Tag::getTitle)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();

        return new ArticleCardDTO(
                article.getId(),
                article.getTitle(),
                tagTitles,
                article.getArticleType().getType(),
                article.getImgPath()
        );
    }

}