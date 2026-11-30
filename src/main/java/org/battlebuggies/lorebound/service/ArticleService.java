package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.model.Tag;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.repository.ArticleRepository;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.battlebuggies.lorebound.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

@Service
public class ArticleService {

    @Autowired
    ArticleRepository articleRepository;

    @Autowired
    CampaignRepository campaignRepository;

    @Autowired
    TagRepository tagRepository;

    public void createArticle(ArticleCreate request) {
        Set<Tag> ourTags =  new TreeSet<>(Comparator.comparing(Tag::getTitle));
        String[] tags = request.tags().split(",");

        for (String item : tags) {
            Tag currentTag = new Tag(item);
            ourTags.add(currentTag);
            tagRepository.save(currentTag);
        }

        Article article = new Article();
        Campaign campaign = campaignRepository.findById(request.campaignId()).orElseThrow(
                () -> new CampaignNotFound("message"));

        article.setTitle(request.title());
        article.setBody("Create template + " + request.type());
        article.setCampaign(campaign);
        article.setTags(ourTags);
        article.setImgPath(request.imgPath());
        article.setStatus(request.isPublished());
        articleRepository.save(article);

        System.out.println(request);
    }
}
