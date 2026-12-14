package org.battlebuggies.lorebound.service;

import jakarta.transaction.Transactional;
import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.dto.FilterOptionsDTO;
import org.battlebuggies.lorebound.dto.PageResponse;
import org.battlebuggies.lorebound.exceptions.ArticleNotFound;
import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
import org.battlebuggies.lorebound.exceptions.TemplateFieldNotFound;
import org.battlebuggies.lorebound.model.*;
import org.battlebuggies.lorebound.model.dto.*;
import org.battlebuggies.lorebound.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ArticleService {
    // FOR PAGINATION
    public static final int PAGE_SIZE = 6;

    private final ArticleRepository articleRepository;
    private final CampaignRepository campaignRepository;
    private final ArticleTypeRepository articleTypeRepository;
    private final TemplateFieldRepository templateFieldRepository;
    private final TagService tagService;

    public ArticleService(
            ArticleRepository articleRepository,
            CampaignRepository campaignRepository,
            ArticleTypeRepository articleTypeRepository,
            TemplateFieldRepository templateFieldRepository,
            TagService tagService) {

        this.articleRepository = articleRepository;
        this.campaignRepository = campaignRepository;
        this.articleTypeRepository = articleTypeRepository;
        this.templateFieldRepository = templateFieldRepository;
        this.tagService = tagService;
    }

    public int createArticle(ArticleCreate request) {

        Campaign campaign = campaignRepository.findById(request.campaignId())
                .orElseThrow(() -> new CampaignNotFound(
                        "Campaign not found: " + request.campaignId()));

        ArticleType articleType = articleTypeRepository
                .findByTypeIgnoreCase(request.type())
                .orElseThrow(() -> new ArticleTypeNotFound(
                        "Article type not found: " + request.type()));

        Article article = new Article();

        article.setCampaign(campaign);
        article.setType(articleType);
        article.setTitle(request.title());
        article.setBody(request.body());
        article.setImgPath(request.imgPath());
        article.setStatus(request.isPublished());

        article.setTags(
                tagService.getOrCreateTags(
                        Arrays.asList(request.tags().split(","))
                )
        );

        article.setFields(
                createFieldValues(article, request.fields())
        );

        return articleRepository.save(article).getId();
    }

    @Transactional
    public ArticleResponse getArticle(int id) {

        Article article = findArticleById(id);

        List<FieldValueResponse> fields = new ArrayList<>();

        for (FieldValue value : article.getFields()) {
            fields.add(new FieldValueResponse(
                    value.getTemplateField().getId(),
                    value.getTemplateField().getTitle(),
                    value.getValue()
            ));
        }

        Set<String> tags = new HashSet<>();

        for (Tag tag : article.getTags()) {
            tags.add(tag.getTitle());
        }

        return new ArticleResponse(
                article.getId(),
                article.getCampaign().getId(),
                article.getArticleType().getType(),
                article.getTitle(),
                article.getBody(),
                article.getImgPath(),
                article.isStatus(),
                tags,
                fields
        );
    }

    @Transactional
    public void updateArticle(int id, ArticleEdit request) {

        Article article = findArticleById(id);

        article.setTitle(request.title());
        article.setBody(request.body());
        article.setImgPath(request.imgPath());
        article.setStatus(request.isPublished());

        article.setTags(
                tagService.getOrCreateTags(request.tags())
        );

        updateFieldValues(article, request.fields());
    }

    @Transactional
    public void deleteArticle(int id) {

        articleRepository.delete(findArticleById(id));
    }

    private Article findArticleById(int id) {

        return articleRepository.findById(id)
                .orElseThrow(() ->
                        new ArticleNotFound(
                                "Article not found: " + id));
    }

    private List<FieldValue> createFieldValues(
            Article article,
            List<FieldValueRequest> requests) {

        List<FieldValue> fieldValues = new ArrayList<>();

        for (FieldValueRequest request : requests) {

            TemplateField templateField = templateFieldRepository
                    .findById(request.templateFieldId())
                    .orElseThrow(() ->
                            new TemplateFieldNotFound(
                                    "Template field not found: "
                                            + request.templateFieldId()));

            FieldValue fieldValue = new FieldValue();

            fieldValue.setArticle(article);
            fieldValue.setTemplateField(templateField);
            fieldValue.setValue(request.value());

            fieldValues.add(fieldValue);
        }

        return fieldValues;
    }

    private void updateFieldValues(
            Article article,
            List<FieldValueRequest> requests) {

        for (FieldValueRequest request : requests) {

            FieldValue existingField = article.getFields()
                    .stream()
                    .filter(field ->
                            field.getTemplateField().getId()
                                    == request.templateFieldId())
                    .findFirst()
                    .orElseThrow(() ->
                            new TemplateFieldNotFound(
                                    "Invalid article field"));

            existingField.setValue(request.value());
        }
    }

    @Transactional
    public PageResponse<ArticleCardDTO> getAllArticles(int campaignId, Integer articleTypeId, List<Integer> tagIds, boolean drafts, int page) {
        boolean noTags = tagIds == null || tagIds.isEmpty();
        List<Integer> ids = noTags ? List.of(-1) : tagIds; // placeholder so the list is never empty

        // Sorted, so the same article never moves between pages
        Pageable pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by("title", "id"));

        boolean published = !drafts;

        Page<ArticleCardDTO> cards = articleRepository
                .filter(campaignId, articleTypeId, noTags, ids, published, pageable)
                .map(ArticleCardDTO::translate);

        return PageResponse.from(cards);
    }

    public FilterOptionsDTO getFilterOptions(int campaignId) {
        var byTitle = java.util.Comparator.comparing(FilterOptionsDTO.Option::title, String.CASE_INSENSITIVE_ORDER);

        var types = articleRepository.findTypesInCampaign(campaignId).stream()
                .map(type -> new FilterOptionsDTO.Option(type.getId(), type.getType()))
                .sorted(byTitle)
                .toList();
        var tags = articleRepository.findTagsInCampaign(campaignId).stream()
                .map(tag -> new FilterOptionsDTO.Option(tag.getId(), tag.getTitle()))
                .sorted(byTitle)
                .toList();
        return new FilterOptionsDTO(types, tags);
    }

    @Transactional
    public ArticleResponse getArticleWithLinks(int id) {

        Article article = findArticleById(id);

        List<FieldValueResponse> fields = new ArrayList<>();

        for (FieldValue value : article.getFields()) {
            fields.add(new FieldValueResponse(
                    value.getTemplateField().getId(),
                    value.getTemplateField().getTitle(),
                    value.getValue()
            ));
        }

        Set<String> tags = new HashSet<>();

        for (Tag tag : article.getTags()) {
            tags.add(tag.getTitle());
        }

        return new ArticleResponse(
                article.getId(),
                article.getCampaign().getId(),
                article.getArticleType().getType(),
                article.getTitle(),
                processArticleLinks(article),
                article.getImgPath(),
                article.isStatus(),
                tags,
                fields
        );
    }

    private String processArticleLinks(Article sourceArticle) {
        Pattern pattern = Pattern.compile("\\[\\[(.*?)\\]\\]");
        Matcher matcher = pattern.matcher(sourceArticle.getBody());

        // Saml alle titler
        Set<String> titles = new HashSet<>();

        while (matcher.find()) {
            titles.add(matcher.group(1).trim().toLowerCase());
        }

        if (titles.isEmpty()) {
            return sourceArticle.getBody();
        }

        // Hent alle artikler i én query
        List<Article> linkedArticles =
                articleRepository.findByCampaignIdAndTitleInIgnoreCase(sourceArticle.getCampaign().getId(), titles);

        Map<String, Article> articleMap = new HashMap<>();

        for (Article linkedArticle : linkedArticles) {
            articleMap.put(
                    linkedArticle.getTitle().toLowerCase(),
                    linkedArticle
            );
        }

        // Lav erstatningerne
        matcher.reset();

        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String title = matcher.group(1).trim();

            Article linkedArticle =
                    articleMap.get(title.toLowerCase());

            String replacement;

            if (linkedArticle != null) {
                replacement = """
                        <a href="#/campaign/%d/article/%d">%s</a>
                        """.formatted(
                        linkedArticle.getCampaign().getId(),
                        linkedArticle.getId(),
                        title
                );
            } else {
                replacement = title;
            }

            matcher.appendReplacement(
                    result,
                    Matcher.quoteReplacement(replacement)
            );
        }

        matcher.appendTail(result);

        return result.toString();
    }
}