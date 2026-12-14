package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.ArticleType;
import org.battlebuggies.lorebound.model.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Integer> {

    @Query("""
            select a from Article a
            where a.campaign.id = :campaignId
              and (:typeId is null or a.articleType.id = :typeId)
              and (:noTags = true or exists (select t from a.tags t where t.id in :tagIds))
              and a.status = :published
            """)
    Page<Article> filter(int campaignId, Integer typeId, boolean noTags, List<Integer> tagIds, boolean published, Pageable pageable);

    // Filter options: only the types and tags that are used by articles in this campaign
    @Query("select distinct t from Article a join a.articleType t where a.campaign.id = :campaignId")
    List<ArticleType> findTypesInCampaign(int campaignId);

    @Query("select distinct t from Article a join a.tags t where a.campaign.id = :campaignId")
    List<Tag> findTagsInCampaign(int campaignId);

    @Query("""
    SELECT a
    FROM Article a
    WHERE a.campaign.id = :campaignId
    AND LOWER(a.title) IN :titles
    """)
    List<Article> findByCampaignIdAndTitleInIgnoreCase(
            int campaignId,
            Collection<String> titles
    );
}