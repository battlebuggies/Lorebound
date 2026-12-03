package org.battlebuggies.lorebound.service;

import jakarta.transaction.Transactional;
import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
import org.battlebuggies.lorebound.model.*;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.model.dto.ArticleEdit;
import org.battlebuggies.lorebound.model.dto.ArticleResponse;
import org.battlebuggies.lorebound.repository.ArticleRepository;
import org.battlebuggies.lorebound.repository.ArticleTypeRepository;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.battlebuggies.lorebound.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    @Autowired
    ArticleRepository articleRepository;

    @Autowired
    CampaignRepository campaignRepository;

    @Autowired
    TagRepository tagRepository;

    @Autowired
    ArticleTypeRepository articleTypeRepository;

    //TODO: private List<FieldValue> fields;  From Database. Should be seeded onstart of spring application
    public int createArticle(ArticleCreate request) {
        Set<Tag> ourTags =  new TreeSet<>(Comparator.comparing(Tag::getTitle));
        String[] tags = request.tags().split(",");

        for (String item : tags) {
            Tag currentTag = new Tag(item);
            ourTags.add(currentTag);
            tagRepository.save(currentTag);
        }


        Article article = new Article();
        Campaign campaign = campaignRepository.findById(request.campaignId()).orElseThrow(
                () -> new CampaignNotFound("Couldn't find a campaign to populate article in create articles: " + request.campaignId()));

        ArticleType articleType = articleTypeRepository.findByTypeIgnoreCase(request.type()).orElseThrow(
                () -> new ArticleTypeNotFound("Couldn't find an Article Type to populate article in create articles: " + request.type())
        );

        article.setTitle(request.title());
        article.setType(articleType);
        // Instead of having a service, should look up in the database for the templates.
        //So that it can be changed without restarting the Spring Application and easier changed.
        article.setBody("");
        article.setCampaign(campaign);
        article.setTags(ourTags);
        article.setImgPath(request.imgPath());
        article.setStatus(request.isPublished());

        List<FieldValue> articleFieldValues = new ArrayList<>();
        for (String fields: request.fields()) {
            FieldValue value = new FieldValue();
            value.setArticle(article);
            value.setValue(fields);
            articleFieldValues.add(value);
        }

        article.setFields(articleFieldValues);

        Article savedArticle = articleRepository.save(article);
        return savedArticle.getId();
    }

    @Transactional()
    public ArticleResponse getArticle(int id){
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Article not found"));

        List<String> fields = new ArrayList<>();
        for (FieldValue value : article.getFields()){
            fields.add(value.getValue());
        }

        return new ArticleResponse(
                article.getId(),
                article.getCampaign().getId(),
                article.getType().getType(),
                article.getTitle(),
                article.getBody(),
                article.getImgPath(),
                article.isStatus(),
                article.getTags().stream().map(Tag::getTitle).collect(Collectors.toSet()),
                fields
        );
    }

    @Transactional
    public void updateArticle(int id, ArticleEdit request) {
        Article article = articleRepository.findById(id)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Article not found"
                ));

        article.setTitle(request.title());
        article.setBody(request.body());
        article.setImgPath(request.imgPath());
        article.setStatus(request.isPublished());

        Set<Tag> updatedTags = new HashSet<>();
        for (String title: request.tags()) {
            String cleanTitle = title.trim();
            if (cleanTitle.isEmpty())
                continue;

            // Search database for existing tag otherwise create a new one bishes
            Tag tag = tagRepository.findByTitleIgnoreCase(cleanTitle)
                    .stream()
                    .findFirst()
                    .orElseGet(() -> tagRepository.save(new Tag(cleanTitle)));
            updatedTags.add(tag);
        }
        article.setTags(updatedTags);

        articleRepository.save(article);
    }

}
