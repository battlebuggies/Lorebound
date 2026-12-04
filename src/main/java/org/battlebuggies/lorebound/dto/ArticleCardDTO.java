package org.battlebuggies.lorebound.dto;

import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.Tag;

import java.util.List;
import java.util.Set;

public record ArticleCardDTO(
        int id,
        String title,
        Set <Tag> tags,
        String articleType,
        String imgPath
) {

    public static ArticleCardDTO translate(Article article) {
        return new ArticleCardDTO(
                article.getId(),
                article.getTitle(),
                article.getTags(),
                article.getArticleType().getType(),
                article.getImgPath()
        );
    }

}
