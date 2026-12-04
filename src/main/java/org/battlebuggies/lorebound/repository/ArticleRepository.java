package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article,Integer> {

    List<Article> findAllByCampaignId(int campaignId);

}
