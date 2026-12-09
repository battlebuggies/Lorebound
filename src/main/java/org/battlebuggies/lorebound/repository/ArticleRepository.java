package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
}
