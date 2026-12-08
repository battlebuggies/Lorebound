package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import org.battlebuggies.lorebound.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article,Integer> {

    List<Article> findAllByCampaignId(int campaignId);

        @Query("""
            select a from Article a
            where a.campaign.id = :campaignId
              and (:typeId is null or a.articleType.id = :typeId)
              and (:noTags = true or exists (select t from a.tags t where t.id in :tagIds))
            """)
        List<Article> filter(int campaignId, Integer typeId, boolean noTags, List<Integer> tagIds);
    }



