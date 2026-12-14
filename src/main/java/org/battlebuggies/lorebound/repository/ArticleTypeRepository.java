package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.ArticleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArticleTypeRepository extends JpaRepository<ArticleType, Integer> {

    Optional<ArticleType> findByTypeIgnoreCase(String type);
}
